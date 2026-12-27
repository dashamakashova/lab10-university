public class Institute {
    private String name;
    private String address;

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + " (" + address + ")";
    }
}
