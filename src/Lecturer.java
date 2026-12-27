import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList<>();

    public Lecturer(String id, String name, String email,
                    String fieldOfStudy, Institute institute) {
        super(id, name, email, fieldOfStudy, institute);
    }

    public void assignCourse(Course course) {
        if (courses.contains(course)) {
            throw new IllegalArgumentException("Курс уже назначен преподавателю.");
        }
        courses.add(course);
    }

    @Override
    public String toString() {
        return super.toString() + " | курсы: " + courses;
    }
}
