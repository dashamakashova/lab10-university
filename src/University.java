import java.util.ArrayList;
import java.util.List;

public class University {
    private String name;
    private List<Faculty> faculties = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public void addFaculty(Faculty faculty) {
        if (!employees.contains(faculty.getDean())) {
            throw new IllegalArgumentException("Декан должен быть сотрудником университета.");
        }
        faculties.add(faculty);
    }

    public void registerEmployee(Employee employee) {
        if (findEmployee(employee.getId()) != null) {
            throw new IllegalArgumentException("Сотрудник с таким кодом уже есть.");
        }
        employees.add(employee);
    }

    public void addCourse(Course course) {
        if (findCourse(course.getId()) != null) {
            throw new IllegalArgumentException("Номер курса уже используется.");
        }
        courses.add(course);
    }

    public void addProject(Project project) {
        if (findProject(project.getName()) != null) {
            throw new IllegalArgumentException("Проект с таким названием уже есть.");
        }
        projects.add(project);
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public Employee findEmployee(String id) {
        for (Employee employee : employees) {
            if (employee.getId().equalsIgnoreCase(id)) {
                return employee;
            }
        }
        return null;
    }

    public Institute findInstitute(String name) {
        for (Faculty faculty : faculties) {
            Institute institute = faculty.findInstitute(name);
            if (institute != null) {
                return institute;
            }
        }
        return null;
    }

    public Course findCourse(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public Project findProject(String name) {
        for (Project project : projects) {
            if (project.getName().equalsIgnoreCase(name)) {
                return project;
            }
        }
        return null;
    }

    public Participation recordParticipation(String id, String projectName, int hours) {
        Employee employee = findEmployee(id);
        if (!(employee instanceof ResearchAssociate)) {
            throw new IllegalArgumentException("Научный сотрудник не найден.");
        }
        Project project = findProject(projectName);
        if (project == null) {
            throw new IllegalArgumentException("Проект не найден.");
        }
        return ((ResearchAssociate) employee).participate(project, hours);
    }

    public void assignCourse(String id, int courseId) {
        Employee employee = findEmployee(id);
        if (!(employee instanceof Lecturer)) {
            throw new IllegalArgumentException("Преподаватель не найден.");
        }
        Course course = findCourse(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Курс не найден.");
        }
        ((Lecturer) employee).assignCourse(course);
    }

    public void printInfo() {
        System.out.println("\nУниверситет: " + name);
        for (Faculty faculty : faculties) {
            faculty.printInfo();
        }
        System.out.println("Сотрудники (" + getEmployeeCount() + "):");
        for (Employee employee : employees) {
            System.out.println("  " + employee);
        }
        System.out.println("Учебные курсы: " + courses);
        System.out.println("Научные проекты: " + projects);
    }
}
