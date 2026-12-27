import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private Main() {
    }

    public static void main(String[] args) {
        University university = seed();
        System.out.println("Университетская информационная система");
        try (Scanner input = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n1 — Просмотреть сведения об университете");
                System.out.println("2 — Зарегистрировать научного сотрудника");
                System.out.println("3 — Добавить участие в проекте");
                System.out.println("4 — Назначить курс преподавателю");
                System.out.println("0 — Выход");
                System.out.print("Выберите действие: ");
                if (!input.hasNextLine()) {
                    break;
                }
                String choice = input.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> university.printInfo();
                        case "2" -> registerResearcher(input, university);
                        case "3" -> recordParticipation(input, university);
                        case "4" -> assignCourse(input, university);
                        case "0" -> {
                            System.out.println("Работа завершена.");
                            return;
                        }
                        default -> System.out.println("Неизвестная команда.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Ошибка: " + ex.getMessage());
                }
            }
        }
    }

    private static University seed() {
        University university = new University("Учебный университет");
        Employee dean = new AdministrativeEmployee("A001", "Смирнова Е.А.", "dean@example.com");
        university.registerEmployee(dean);

        Faculty faculty = new Faculty("Компьютерных наук", dean);
        Institute software = new Institute("ИС", "Корпус 1, ауд. 301");
        Institute mathematics = new Institute("ПМ", "Корпус 2, ауд. 210");
        faculty.addInstitute(software);
        faculty.addInstitute(mathematics);
        university.addFaculty(faculty);

        ResearchAssociate researcher = new ResearchAssociate(
                "R001", "Орлова Н.В.", "research@example.com", "Анализ данных", mathematics);
        Lecturer lecturer = new Lecturer(
                "L001", "Петров А.С.", "lecturer@example.com", "Информационные системы", software);
        university.registerEmployee(researcher);
        university.registerEmployee(lecturer);
        university.addCourse(new Course(101, "Базы данных", 4));
        university.addProject(new Project("Анализ данных",
                LocalDate.of(2026, 9, 1), LocalDate.of(2027, 5, 31)));
        return university;
    }

    private static void registerResearcher(Scanner input, University university) {
        System.out.print("Социальный код: ");
        String id = input.nextLine().trim();
        System.out.print("Имя: ");
        String name = input.nextLine().trim();
        System.out.print("E-mail: ");
        String email = input.nextLine().trim();
        System.out.print("Область исследований: ");
        String field = input.nextLine().trim();
        System.out.print("Кафедра (ИС / ПМ): ");
        Institute institute = university.findInstitute(input.nextLine().trim());
        if (institute == null) {
            throw new IllegalArgumentException("Кафедра не найдена.");
        }
        university.registerEmployee(new ResearchAssociate(id, name, email, field, institute));
        System.out.println("Сотрудник зарегистрирован. Всего сотрудников: " + university.getEmployeeCount());
    }

    private static void recordParticipation(Scanner input, University university) {
        System.out.print("Код научного сотрудника (например, R001): ");
        String id = input.nextLine().trim();
        System.out.print("Название проекта (Анализ данных): ");
        String projectName = input.nextLine().trim();
        System.out.print("Количество часов: ");
        int hours = Integer.parseInt(input.nextLine().trim());
        Participation participation = university.recordParticipation(id, projectName, hours);
        System.out.println("Участие добавлено: " + participation);
    }

    private static void assignCourse(Scanner input, University university) {
        System.out.print("Код преподавателя (например, L001): ");
        String id = input.nextLine().trim();
        System.out.print("Номер курса (101): ");
        int courseId = Integer.parseInt(input.nextLine().trim());
        university.assignCourse(id, courseId);
        System.out.println("Курс назначен.");
    }
}
