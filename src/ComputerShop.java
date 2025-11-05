import java.util.ArrayList;
import java.util.Scanner;

public class ComputerShop {
    private ArrayList<Computer> computers;
    private Scanner scanner;

    public ComputerShop() {
        computers = new ArrayList<>();
        scanner = new Scanner(System.in);

        // Добавляем несколько компьютеров для примера
        addSampleComputers();
    }

    private void addSampleComputers() {
        computers.add(new Computer(
                Brand.DELL,
                new Processor("Intel Core i5", 3.2, 6),
                new Memory("DDR4", 16, 3200),
                new Monitor("Dell UltraSharp", 24.0, "1920x1080"),
                45000
        ));

        computers.add(new Computer(
                Brand.HP,
                new Processor("AMD Ryzen 7", 3.6, 8),
                new Memory("DDR4", 32, 3600),
                new Monitor("HP Pavilion", 27.0, "2560x1440"),
                65000
        ));

        computers.add(new Computer(
                Brand.APPLE,
                new Processor("Apple M1", 3.2, 8),
                new Memory("LPDDR4", 16, 4266),
                new Monitor("Apple Studio Display", 27.0, "5120x2880"),
                150000
        ));
    }

    // Добавление компьютера
    public void addComputer() {
        System.out.println("=== ДОБАВЛЕНИЕ НОВОГО КОМПЬЮТЕРА ===");

        System.out.println("Выберите бренд:");
        Brand[] brands = Brand.values();
        for (int i = 0; i < brands.length; i++) {
            System.out.println((i + 1) + ". " + brands[i].getName());
        }
        System.out.print("Ваш выбор: ");
        int brandChoice = scanner.nextInt() - 1;

        System.out.print("Модель процессора: ");
        scanner.nextLine(); // очистка буфера
        String procModel = scanner.nextLine();

        System.out.print("Частота процессора (GHz): ");
        double procFreq = scanner.nextDouble();

        System.out.print("Количество ядер: ");
        int procCores = scanner.nextInt();

        System.out.print("Тип памяти: ");
        scanner.nextLine();
        String memType = scanner.nextLine();

        System.out.print("Объем памяти (GB): ");
        int memSize = scanner.nextInt();

        System.out.print("Частота памяти (MHz): ");
        double memFreq = scanner.nextDouble();

        System.out.print("Модель монитора: ");
        scanner.nextLine();
        String monitorModel = scanner.nextLine();

        System.out.print("Размер монитора (дюймы): ");
        double monitorSize = scanner.nextDouble();

        System.out.print("Разрешение монитора: ");
        scanner.nextLine();
        String monitorRes = scanner.nextLine();

        System.out.print("Цена: ");
        double price = scanner.nextDouble();

        Computer newComputer = new Computer(
                brands[brandChoice],
                new Processor(procModel, procFreq, procCores),
                new Memory(memType, memSize, memFreq),
                new Monitor(monitorModel, monitorSize, monitorRes),
                price
        );

        computers.add(newComputer);
        System.out.println("Компьютер успешно добавлен!");
    }

    // Удаление компьютера
    public void removeComputer() {
        System.out.println("=== УДАЛЕНИЕ КОМПЬЮТЕРА ===");
        displayAllComputers();

        if (computers.isEmpty()) {
            System.out.println("Магазин пуст!");
            return;
        }

        System.out.print("Введите номер компьютера для удаления: ");
        int index = scanner.nextInt() - 1;

        if (index >= 0 && index < computers.size()) {
            Computer removed = computers.remove(index);
            System.out.println("Компьютер " + removed.getBrand().getName() + " удален!");
        } else {
            System.out.println("Неверный номер!");
        }
    }

    // Поиск компьютера
    public void searchComputer() {
        System.out.println("=== ПОИСК КОМПЬЮТЕРА ===");

        System.out.println("Выберите бренд для поиска:");
        Brand[] brands = Brand.values();
        for (int i = 0; i < brands.length; i++) {
            System.out.println((i + 1) + ". " + brands[i].getName());
        }
        System.out.print("Ваш выбор: ");
        int brandChoice = scanner.nextInt() - 1;

        System.out.print("Максимальная цена: ");
        double maxPrice = scanner.nextDouble();

        Brand selectedBrand = brands[brandChoice];
        boolean found = false;

        System.out.println("\n=== РЕЗУЛЬТАТЫ ПОИСКА ===");
        for (Computer computer : computers) {
            if (computer.matchesSearch(selectedBrand, maxPrice)) {
                computer.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Компьютеры по вашему запросу не найдены.");
        }
    }

    // Показать все компьютеры
    public void displayAllComputers() {
        System.out.println("=== ВСЕ КОМПЬЮТЕРЫ В МАГАЗИНЕ ===");
        if (computers.isEmpty()) {
            System.out.println("Магазин пуст!");
            return;
        }

        for (int i = 0; i < computers.size(); i++) {
            System.out.println((i + 1) + ".");
            computers.get(i).displayInfo();
        }
    }

    // Главное меню
    public void run() {
        boolean running = true;

        while (running) {
            System.out.println("=== ИНТЕРНЕТ-МАГАЗИН КОМПЬЮТЕРНОЙ ТЕХНИКИ ===");
            System.out.println("1. Показать все компьютеры");
            System.out.println("2. Добавить компьютер");
            System.out.println("3. Удалить компьютер");
            System.out.println("4. Найти компьютер");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayAllComputers();
                    break;
                case 2:
                    addComputer();
                    break;
                case 3:
                    removeComputer();
                    break;
                case 4:
                    searchComputer();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор!");
            }

            System.out.println();
        }

        scanner.close();
        System.out.println("До свидания!");
    }
}