package lesson03.task3;
import java.util.Scanner;

class Human {
    String fullName;
    String birthDate;
    String phone;
    String city;
    String country;
    String address;

    void input(Scanner sc) {
        System.out.print("ФИО: ");
        fullName = sc.nextLine();
        System.out.print("Дата рождения: ");
        birthDate = sc.nextLine();
        System.out.print("Телефон: ");
        phone = sc.nextLine();
        System.out.print("Город: ");
        city = sc.nextLine();
        System.out.print("Страна: ");
        country = sc.nextLine();
        System.out.print("Домашний адрес: ");
        address = sc.nextLine();
    }

    void print() {
        System.out.println("ФИО: " + fullName);
        System.out.println("Дата рождения: " + birthDate);
        System.out.println("Телефон: " + phone);
        System.out.println("Город: " + city);
        System.out.println("Страна: " + country);
        System.out.println("Адрес: " + address);
    }

    String getFullName() {
        return fullName;
    }
    void setFullName(String fullName) {
        this.fullName = fullName;
    }
    String getPhone() {
        return phone;
    }
    void setPhone(String phone) {
        this.phone = phone;
    }
}

class City {
    String name;
    String region;
    String country;
    int population;
    String postalCode;
    String phoneCode;

    void input(Scanner sc) {
        System.out.print("Название города: ");
        name = sc.nextLine();
        System.out.print("Регион: ");
        region = sc.nextLine();
        System.out.print("Страна: ");
        country = sc.nextLine();
        System.out.print("Количество жителей: ");
        population = sc.nextInt();
        sc.nextLine();
        System.out.print("Почтовый индекс: ");
        postalCode = sc.nextLine();
        System.out.print("Телефонный код: ");
        phoneCode = sc.nextLine();
    }

    void print() {
        System.out.println("Город: " + name);
        System.out.println("Регион: " + region);
        System.out.println("Страна: " + country);
        System.out.println("Жителей: " + population);
        System.out.println("Индекс: " + postalCode);
        System.out.println("Телефонный код: " + phoneCode);
    }

    String getName() {
        return name;
    }
    void setName(String name) {
        this.name = name;
    }
    int getPopulation() {
        return population;
    }
    void setPopulation(int population) {
        this.population = population;
    }
}

class Country {
    String name;
    String continent;
    int population;
    String phoneCode;
    String capital;
    String cities;

    void input(Scanner sc) {
        System.out.print("Название страны: ");
        name = sc.nextLine();
        System.out.print("Континент: ");
        continent = sc.nextLine();
        System.out.print("Количество жителей: ");
        population = sc.nextInt();
        sc.nextLine();
        System.out.print("Телефонный код: ");
        phoneCode = sc.nextLine();
        System.out.print("Столица: ");
        capital = sc.nextLine();
        System.out.print("Города страны: ");
        cities = sc.nextLine();
    }

    void print() {
        System.out.println("Страна: " + name);
        System.out.println("Континент: " + continent);
        System.out.println("Жителей: " + population);
        System.out.println("Телефонный код: " + phoneCode);
        System.out.println("Столица: " + capital);
        System.out.println("Города: " + cities);
    }

    String getName() {
        return name;
    }
    void setName(String name) {
        this.name = name;
    }
    String getCapital() {
        return capital;
    }
    void setCapital(String capital) {
        this.capital = capital;
    }
}

class Fraction {
    private int numerator;
    private int denominator;

    void input(Scanner sc) {
        System.out.print("Числитель: ");
        numerator = sc.nextInt();
        System.out.print("Знаменатель: ");
        denominator = sc.nextInt();
        if (denominator == 0) {
            System.out.println("Знаменатель не может быть 0, ставим 1");
            denominator = 1;
        }
    }

    void print() {
        System.out.println(numerator + "/" + denominator);
    }

    int getNumerator() { return numerator; }
    void setNumerator(int numerator) { this.numerator = numerator; }

    int getDenominator() { return denominator; }
    void setDenominator(int denominator) {
        if (denominator != 0) this.denominator = denominator;
    }

    private static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        return a;
    }

    private static int lcm(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }

    Fraction plus(Fraction other) {
        int common = lcm(this.denominator, other.denominator);
        Fraction res = new Fraction();
        res.numerator = this.numerator * (common / this.denominator) + other.numerator * (common / other.denominator);
        res.denominator = common;
        return res;
    }

    Fraction minus(Fraction other) {
        int common = lcm(this.denominator, other.denominator);
        Fraction res = new Fraction();
        res.numerator = this.numerator * (common / this.denominator) - other.numerator * (common / other.denominator);
        res.denominator = common;
        return res;
    }

    Fraction multi(Fraction other) {
        Fraction res = new Fraction();
        res.numerator = this.numerator * other.numerator;
        res.denominator = this.denominator * other.denominator;
        return res;
    }

    Fraction del(Fraction other) {
        Fraction res = new Fraction();
        res.numerator = this.numerator * other.denominator;
        res.denominator = this.denominator * other.numerator;
        return res;
    }
}