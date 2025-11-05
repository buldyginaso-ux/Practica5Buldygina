public class TestMovable {
    public static void main(String[] args) {
        System.out.println("=== Тестирование MovablePoint ===");
        MovablePoint point = new MovablePoint(0, 0, 2, 3);
        System.out.println("Начальное положение: " + point);
        point.moveRight();
        point.moveDown();
        System.out.println("После движения: " + point);

        System.out.println("\n=== Тестирование MovableCircle ===");
        MovableCircle circle = new MovableCircle(10, 10, 1, 1, 5);
        System.out.println("Начальное положение: " + circle);
        circle.moveUp();
        circle.moveLeft();
        System.out.println("После движения: " + circle);

        System.out.println("\n=== Тестирование MovableRectangle ===");
        MovableRectangle rectangle = new MovableRectangle(0, 0, 5, 5, 2, 2);
        System.out.println("Начальное положение: " + rectangle);
        rectangle.moveRight();
        rectangle.moveDown();
        System.out.println("После движения: " + rectangle);

        // Демонстрация полиморфизма
        System.out.println("\n=== Полиморфизм с интерфейсом Movable ===");
        Movable[] movables = {point, circle, rectangle};

        for (Movable movable : movables) {
            System.out.println("Двигаем объект...");
            movable.moveUp();
            movable.moveRight();
            System.out.println("Результат: " + movable);
            System.out.println();
        }
    }
}