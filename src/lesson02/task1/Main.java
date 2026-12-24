package lesson02.task1;

public class Main {
    public static void main(String[] args) {
        Point a = new Point(0, 0);
        Point b = new Point(3, 4);
        Point origin = new Point();

        System.out.println("Точка A: " + a);
        System.out.println("Точка B: " + b);
        System.out.println("Точка по умолчанию: " + origin);
        System.out.printf("Расстояние A→B: %.1f%n", a.distanceTo(b));
        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.equals(new Point(0,0)): " + a.equals(new Point(0, 0)));
        System.out.println("a.equals(null): " + a.equals(null));
        System.out.println("Всего создано точек: " + Point.getCount());
    }
}