import java.util.Objects;

public class Participation {
    private Project project;
    private int hours;

    public Participation(Project project, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть больше нуля.");
        }
        this.project = Objects.requireNonNull(project);
        this.hours = hours;
    }

    public Project getProject() {
        return project;
    }

    @Override
    public String toString() {
        return project + ", " + hours + " ч.";
    }
}
