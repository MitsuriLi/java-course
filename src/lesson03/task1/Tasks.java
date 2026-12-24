package lesson03.task1;
import java.util.Arrays;

class Task1 {
    static void run() {
        System.out.println("Максимум из трёх чисел: " + maxOfThree(5, 12, 7));
    }

    static int maxOfThree(int a, int b, int c) {
        int max = a;
        if (b > max)
            max = b;
        if (c > max)
            max = c;
        return max;
    }
}

class Task2 {
    static void run() {
        System.out.println("Минимум из пяти чисел: " + minOfFive(10, 3, 8, 1, 6));
    }

    static int minOfFive(int a, int b, int c, int d, int e) {
        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        if (d < min) min = d;
        if (e < min) min = e;
        return min;
    }
}

class Task3 {
    static void run() {
        int[] arr = {10, 20, 30, 40};
        System.out.println("Среднее арифметическое массива: " + average(arr));
    }

    static double average(int[] arr) {
        int sum = 0;
        for (int v : arr) sum += v;
        return (double)
                sum / arr.length;
    }
}

class Task4 {
    static void run() {
        int[] arr = {10, 20, 30, 40};
        System.out.println("Максимум в массиве: " + maxInArray(arr));
    }

    static int maxInArray(int[] arr) {
        int max = arr[0];
        for (int v : arr) if (v > max) max = v;
        return max;
    }
}

class Task5 {
    static void run() {
        int[] arr = {10, 20, 30, 40};
        System.out.println("Минимум в массиве: " + minInArray(arr));
    }

    static int minInArray(int[] arr) {
        int min = arr[0];
        for (int v : arr) if (v < min) min = v;
        return min;
    }
}

class Task6 {
    static void run() {
        int[] arr = {5, 2, 9, 1, 7};
        System.out.println("Массив до сортировки: " + Arrays.toString(arr));
        sort(arr);
        System.out.println("Массив после сортировки: " + Arrays.toString(arr));
    }

    static void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}

class Task7 {
    static void run() {
        int[] arr = {1, 2, 5, 7, 9};
        int key = 7;
        System.out.println("Ищем число " + key + " в массиве " + Arrays.toString(arr));
        System.out.println("Найден на индексе: " + binarySearch(arr, key));
    }

    static int binarySearch(int[] arr, int key) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == key) return mid;
            if (arr[mid] < key) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }
}