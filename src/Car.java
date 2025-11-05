public class Car implements Nameable, Priceable {
    private String name;
    private String model;
    private double price;

    public Car(String name, String model, double price) {
        this.name = name;
        this.model = model;
        this.price = price;
    }

    @Override
    public String getName() {
        return name + " " + model;
    }

    @Override
    public double getPrice() {
        return price;
    }

    public String toString() {
        return "Автомобиль: " + getName() + ", цена: " + price + " руб.";
    }
}