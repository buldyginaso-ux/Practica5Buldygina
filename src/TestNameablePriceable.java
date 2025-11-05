public class TestNameablePriceable {
    public static void main(String[] args) {
        System.out.println("=== Тестирование интерфейса Nameable ===");

        Nameable[] nameables = {
                new Planet("Земля", 5.972e24),
                new Planet("Марс", 6.39e23),
                new Car("Toyota", "Camry", 2500000),
                new Car("Lada", "Vesta", 800000),
                new Animal("Барсик", "Кот"),
                new Animal("Шарик", "Собака")
        };

        for (Nameable nameable : nameables) {
            System.out.println("Имя: " + nameable.getName() + " | Объект: " + nameable);
        }

        System.out.println("\n=== Тестирование интерфейса Priceable ===");

        Priceable[] priceables = {
                new Car("BMW", "X5", 5000000),
                new Car("Kia", "Rio", 1200000),
                new Product("Ноутбук", 50000, 1),
                new Product("Телефон", 30000, 2),
                new Product("Наушники", 5000, 3)
        };

        double totalCost = 0;
        for (Priceable priceable : priceables) {
            System.out.println("Цена: " + priceable.getPrice() + " руб. | Объект: " + priceable);
            totalCost += priceable.getPrice();
        }

        System.out.println("\nОбщая стоимость всех товаров: " + totalCost + " руб.");

        System.out.println("\n=== Объекты с обоими интерфейсами ===");
        // Car реализует оба интерфейса
        Car myCar = new Car("Honda", "Civic", 1500000);
        System.out.println("Машина: " + myCar.getName());
        System.out.println("Цена: " + myCar.getPrice() + " руб.");

        // Демонстрация полиморфизма
        Nameable nameableCar = myCar;
        Priceable priceableCar = myCar;
        System.out.println("Через Nameable: " + nameableCar.getName());
        System.out.println("Через Priceable: " + priceableCar.getPrice() + " руб.");
    }
}