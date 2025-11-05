public class Computer {
    private Brand brand;
    private Processor processor;
    private Memory memory;
    private Monitor monitor;
    private double price;

    public Computer(Brand brand, Processor processor, Memory memory, Monitor monitor, double price) {
        this.brand = brand;
        this.processor = processor;
        this.memory = memory;
        this.monitor = monitor;
        this.price = price;
    }

    public Brand getBrand() {
        return brand;
    }

    public Processor getProcessor() {
        return processor;
    }

    public Memory getMemory() {
        return memory;
    }

    public Monitor getMonitor() {
        return monitor;
    }

    public double getPrice() {
        return price;
    }

    public void displayInfo() {
        System.out.println("=== КОМПЬЮТЕР ===");
        System.out.println("Бренд: " + brand.getName());
        System.out.println("Процессор: " + processor.getInfo());
        System.out.println("Память: " + memory.getInfo());
        System.out.println("Монитор: " + monitor.getInfo());
        System.out.println("Цена: " + price + " руб.");
        System.out.println();
    }

    public boolean matchesSearch(Brand brand, double maxPrice) {
        return this.brand == brand && this.price <= maxPrice;
    }
}