public class Product implements Priceable {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public double getPrice() {
        return price * quantity;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String toString() {
        return "Товар: " + name + ", цена за единицу: " + price +
                ", количество: " + quantity + ", общая стоимость: " + getPrice() + " руб.";
    }
}