import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = Objects.requireNonNull(dean);
    }

    public void addInstitute(Institute institute) {
        if (findInstitute(institute.getName()) != null) {
            throw new IllegalArgumentException("Кафедра уже существует.");
        }
        institutes.add(institute);
    }

    public Employee getDean() {
        return dean;
    }

    public Institute findInstitute(String name) {
        for (Institute institute : institutes) {
            if (institute.getName().equalsIgnoreCase(name)) {
                return institute;
            }
        }
        return null;
    }

    public void printInfo() {
        System.out.println("Факультет: " + name);
        System.out.println("Декан: " + dean);
        for (Institute institute : institutes) {
            System.out.println("  Кафедра: " + institute);
        }
    }
}
