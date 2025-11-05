public enum Brand {
    DELL("Dell"),
    HP("HP"),
    LENOVO("Lenovo"),
    ASUS("Asus"),
    ACER("Acer"),
    APPLE("Apple");

    private final String name;

    Brand(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}