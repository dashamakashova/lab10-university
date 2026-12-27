public class Course {
    private int id;
    private String name;
    private int weeklyHours;

    public Course(int id, String name, int weeklyHours) {
        if (id <= 0 || weeklyHours <= 0) {
            throw new IllegalArgumentException("Номер и часы курса должны быть положительными.");
        }
        this.id = id;
        this.name = name;
        this.weeklyHours = weeklyHours;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " — " + name + ", " + weeklyHours + " ч/нед.";
    }
}
