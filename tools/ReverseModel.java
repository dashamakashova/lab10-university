import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class ReverseModel {
    private static String type(Type t) {
        if (t instanceof Class<?> c) {
            return c.getSimpleName();
        }
        if (t instanceof ParameterizedType p) {
            return type(p.getRawType()) + "<" + Arrays.stream(p.getActualTypeArguments())
                    .map(ReverseModel::type).collect(Collectors.joining(", ")) + ">";
        }
        return t.getTypeName();
    }

    private static String prefix(int modifiers) {
        return (Modifier.isPublic(modifiers) ? "+" : Modifier.isProtected(modifiers) ? "#" :
                Modifier.isPrivate(modifiers) ? "-" : "~") + " "
                + (Modifier.isStatic(modifiers) ? "{static} " : "");
    }

    private static String params(Executable executable) {
        return Arrays.stream(executable.getParameters())
                .map(p -> p.getName() + " : " + type(p.getParameterizedType()))
                .collect(Collectors.joining(", "));
    }

    public static void main(String[] args) throws Exception {
        Path classesPath = Path.of(args.length == 0 ? "out" : args[0]);
        List<Class<?>> classes = new ArrayList<>();
        try (var files = Files.list(classesPath)) {
            for (Path file : files.sorted().toList()) {
                String name = file.getFileName().toString();
                if (name.endsWith(".class") && !name.contains("$")) {
                    classes.add(Class.forName(name.substring(0, name.length() - 6)));
                }
            }
        }
        Set<Class<?>> domain = new HashSet<>(classes);
        List<String> links = new ArrayList<>();
        System.out.println("@startuml\ntitle Обратный инжиниринг — диаграмма из Java-классов");
        System.out.println("skinparam classAttributeIconSize 0\nskinparam shadowing false\nskinparam linetype polyline\nskinparam nodesep 55\nskinparam ranksep 45\nhide empty members");
        for (Class<?> c : classes) {
            String name = c.getSimpleName();
            if (domain.contains(c.getSuperclass())) {
                links.add(c.getSuperclass().getSimpleName() + " <|-- " + name);
            }
            System.out.println((Modifier.isAbstract(c.getModifiers()) ? "abstract " : "") + "class " + name + " {");
            for (Field f : c.getDeclaredFields()) {
                if (f.isSynthetic()) continue;
                Type t = f.getGenericType();
                System.out.println("  " + prefix(f.getModifiers()) + f.getName() + " : " + type(t));
                if (t instanceof Class<?> target && domain.contains(target)) {
                    links.add(name + " --> \"0..1\" " + target.getSimpleName() + " : " + f.getName());
                } else if (t instanceof ParameterizedType p
                        && p.getActualTypeArguments().length == 1
                        && p.getActualTypeArguments()[0] instanceof Class<?> target
                        && domain.contains(target)) {
                    links.add(name + " --> \"0..*\" " + target.getSimpleName() + " : " + f.getName());
                }
            }
            for (Constructor<?> constructor : c.getDeclaredConstructors()) {
                System.out.println("  " + prefix(constructor.getModifiers()) + name + "(" + params(constructor) + ")");
            }
            Arrays.stream(c.getDeclaredMethods()).filter(m -> !m.isSynthetic())
                    .sorted(Comparator.comparing(Method::getName).thenComparing(Method::toString))
                    .forEach(m -> {
                        System.out.println("  " + prefix(m.getModifiers()) + m.getName() + "(" + params(m)
                                + ") : " + type(m.getGenericReturnType()));
                        if (domain.contains(m.getReturnType()) && c.getSimpleName().equals("Main")) {
                            links.add(name + " ..> " + m.getReturnType().getSimpleName());
                        }
                    });
            System.out.println("}");
        }
        links.stream().distinct().sorted().forEach(System.out::println);
        System.out.println("@enduml");
    }
}
