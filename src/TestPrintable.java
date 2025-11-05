public class TestPrintable {
    public static void main(String[] args) {
        System.out.println("=== Тестирование интерфейса Printable ===\n");

        // Создаем массив типа Printable
        Printable[] printables = {
                new Book("Война и мир", "Лев Толстой", 1869),
                new Book("Преступление и наказание", "Федор Достоевский", 1866),
                new Magazine("Наука и жизнь", 5, "Май"),
                new Magazine("Forbes", 12, "Декабрь"),
                new Shop("Книжный мир", "ул. Пушкина, 10", "Книжный магазин"),
                new Shop("Канцелярия", "пр. Ленина, 25", "Канцелярские товары"),
                new Book("Мастер и Маргарита", "Михаил Булгаков", 1967)
        };

        // В цикле проходим по массиву и вызываем метод print() для каждого объекта
        System.out.println("Печать всех объектов:");
        System.out.println("=====================");

        for (int i = 0; i < printables.length; i++) {
            System.out.println((i + 1) + ".");
            printables[i].print();
            System.out.println();
        }

        // Демонстрация полиморфизма
        System.out.println("=== Демонстрация полиморфизма ===");

        Printable item1 = new Book("1984", "Джордж Оруэлл", 1949);
        Printable item2 = new Magazine("National Geographic", 3, "Март");
        Printable item3 = new Shop("Супермаркет", "ул. Центральная, 1", "Продукты");

        System.out.println("\nРазные объекты через одну ссылку:");
        item1.print();
        System.out.println();
        item2.print();
        System.out.println();
        item3.print();

        // Подсчет разных типов объектов
        System.out.println("\n=== Статистика ===");
        int bookCount = 0;
        int magazineCount = 0;
        int shopCount = 0;

        for (Printable printable : printables) {
            if (printable instanceof Book) {
                bookCount++;
            } else if (printable instanceof Magazine) {
                magazineCount++;
            } else if (printable instanceof Shop) {
                shopCount++;
            }
        }

        System.out.println("Книг: " + bookCount);
        System.out.println("Журналов: " + magazineCount);
        System.out.println("Магазинов: " + shopCount);
        System.out.println("Всего объектов: " + printables.length);
    }
}