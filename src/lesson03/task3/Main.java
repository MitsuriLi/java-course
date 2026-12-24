package lesson03.task3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nВыберите задание (1-4, 0 - выход): ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    Human h = new Human();
                    h.input(sc);
                    System.out.println("\nДанные человека:");
                    h.print();
                }
                case 2 -> {
                    City c = new City();
                    c.input(sc);
                    System.out.println("\nДанные города:");
                    c.print();
                }
                case 3 -> {
                    Country c = new Country();
                    c.input(sc);
                    System.out.println("\nДанные страны:");
                    c.print();
                }
                case 4 -> {
                    Fraction a = new Fraction();
                    Fraction b = new Fraction();

                    System.out.println("Первая дробь:");
                    a.input(sc);
                    System.out.println("Вторая дробь:");
                    b.input(sc);

                    System.out.print("Сложение: ");
                    a.plus(b).print();
                    System.out.print("Вычитание: ");
                    a.minus(b).print();
                    System.out.print("Умножение: ");
                    a.multi(b).print();
                    System.out.print("Деление: ");
                    a.del(b).print();
                }
                case 0 -> {
                    System.out.println("Выход");
                    return;
                }
                default -> System.out.println("Нет такого задания");
            }
        }
    }
}