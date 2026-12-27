import java.time.LocalDate;

public class Project {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;

    public Project(String name, LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Дата окончания раньше даты начала.");
        }
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + startDate + " — " + endDate + ")";
    }
}
