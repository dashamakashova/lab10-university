public abstract class Employee {
    private String id;
    private String name;
    private String email;

    protected Employee(String id, String name, String email) {
        if (id.isBlank() || name.isBlank() || email.isBlank()) {
            throw new IllegalArgumentException("Код, имя и e-mail обязательны.");
        }
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email;
    }
}
