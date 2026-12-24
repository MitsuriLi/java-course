package lesson02.task2;

public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("001", "Анна", 1000);
        BankAccount acc2 = new BankAccount("002", "Иван", 500);
        try {
            acc1.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения: " + e.getMessage());
        }
        try {
            acc1.withdraw(5000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка списания: " + e.getMessage());
        }
        try {
            acc1.transfer(acc2, 100000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }
        System.out.println("Итог: " + acc1);
        System.out.println("Итог: " + acc2);

        try {
            acc1.transfer(acc2, 300);
            System.out.println("Перевод 300 выполнен успешно");
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }
        System.out.println("После перевода: " + acc1);
        System.out.println("После перевода: " + acc2);
    }
}