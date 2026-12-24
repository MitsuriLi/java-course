package lesson03.task2;
import java.util.Scanner;

class Task1 {
    static void run() {
        System.out.println("Fall seven times");
        System.out.println("and");
        System.out.println("stand up eight");
    }
}

class Task2 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите два числа: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Сумма: " + (a + b));
        System.out.println("Разность: " + (a - b));
        System.out.println("Произведение: " + (a * b));
    }
}

class Task3 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите четырёхзначное число: ");
        int n = sc.nextInt();

        int reversed = (n % 10) * 1000 + ((n / 10) % 10) * 100
                + ((n / 100) % 10) * 10 + n / 1000;
        System.out.println("Перевёрнутое: " + reversed);
    }
}

class Task4 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите часы: ");
        int h = sc.nextInt();

        if (h >= 0 && h < 6) System.out.println("Good Night");
        else if (h >= 6 && h < 13) System.out.println("Good Morning");
        else if (h >= 13 && h < 17) System.out.println("Good Day");
        else System.out.println("Good Evening");
    }
}

class Task5 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите шестизначное число: ");
        int n = sc.nextInt();

        int left = n / 100000 + (n / 10000) % 10 + (n / 1000) % 10;
        int right = (n / 100) % 10 + (n / 10) % 10 + n % 10;

        System.out.println(left == right ? "Счастливое" : "Несчастливое");
    }
}

class Task6 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число 1-100: ");
        int n = sc.nextInt();

        if (n < 1 || n > 100) {
            System.out.println("Число должно быть от 1 до 100");
            return;
        }

        if (n % 3 == 0 && n % 5 == 0) System.out.println("Fizz Buzz");
        else if (n % 3 == 0) System.out.println("Fizz");
        else if (n % 5 == 0) System.out.println("Buzz");
        else System.out.println(n);
    }
}

class Task7 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите число: ");
        int n = sc.nextInt();

        long fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println("Факториал: " + fact);
    }
}

class Task8 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите диапазон (от и до): ");
        int from = sc.nextInt();
        int to = sc.nextInt();

        for (int i = from; i <= to; i++) {
            boolean prime = i > 1;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) { prime = false; break; }
            }
            if (prime) System.out.print(i + " ");
        }
        System.out.println();
    }
}

class Task9 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Размер массива: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        int sum = 0;

        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + (double) sum / size);
        System.out.print("Массив: ");
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }
}

class Task10 {
    static void run() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Размер массива: ");
        int size = sc.nextInt();

        int[] arr = new int[size];
        for (int i = 0; i < size; i++) arr[i] = sc.nextInt();

        System.out.print("Искомое число: ");
        int target = sc.nextInt();

        int count = 0;
        for (int v : arr) if (v == target) count++;
        System.out.println("Встречается раз: " + count);
    }
}

class Task11 {
    static void run() {
        System.out.println(sumRange(1, 10));
    }

    static int sumRange(int from, int to) {
        int sum = 0;
        for (int i = from; i <= to; i++) sum += i;
        return sum;
    }
}

class Task12 {
    static void run() {
        int[] arr = {3, 4, 5};
        int[] result = factorials(arr);
        for (int v : result) System.out.print(v + " ");
        System.out.println();
    }

    static int[] factorials(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int fact = 1;
            for (int j = 2; j <= arr[i]; j++) fact *= j;
            result[i] = fact;
        }
        return result;
    }
}