package lesson03.task2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nВыберите задание (1-12, 0 - выход): ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> Task1.run();
                case 2 -> Task2.run();
                case 3 -> Task3.run();
                case 4 -> Task4.run();
                case 5 -> Task5.run();
                case 6 -> Task6.run();
                case 7 -> Task7.run();
                case 8 -> Task8.run();
                case 9 -> Task9.run();
                case 10 -> Task10.run();
                case 11 -> Task11.run();
                case 12 -> Task12.run();
                case 0 -> {
                    System.out.println("Выход");
                    return;
                }
                default -> System.out.println("Нет такого задания");
            }
        }
    }
}