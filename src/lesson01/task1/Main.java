package lesson01.task1;
import java.util.Scanner;


public class Main{
    static final String[] MONTHS = {
            "января", "февраля", "марта", "апреля", "мая", "июня",
            "июля", "августа", "сентября", "октября", "ноября", "декабря"
    };


    static final String[] ANIMALS = {
            "крысы", "быка", "тигра", "кролика", "дракона", "змеи",
            "лошади", "козы", "обезьяны", "петуха", "собаки", "свиньи"
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите дату рождения (например: 5 декабря 1974 г):");

        int day = scanner.nextInt();
        String monthName = scanner.next().toLowerCase();
        int year = scanner.nextInt();

        int month = monthNumber(monthName);

        System.out.println("Знак: " + zodiac(day, month) + " Год: " + yearAnimal(year));
    }


    static int monthNumber(String name) {
        for (int i = 0; i < MONTHS.length; i++) {
            if (MONTHS[i].equals(name)) {
                return i + 1;
            }
        }
        return 0;
    }


    static String zodiac(int day, int month) {
        switch (month) {
            case 1:  return day <= 19 ? "козерог" : "водолей";    // январь: до 19 — козерог, дальше — водолей
            case 2:  return day <= 18 ? "водолей" : "рыбы";       // февраль: граница 18
            case 3:  return day <= 20 ? "рыбы" : "овен";          // март: граница 20
            case 4:  return day <= 19 ? "овен" : "телец";         // апрель: граница 19
            case 5:  return day <= 20 ? "телец" : "близнецы";     // май: граница 20
            case 6:  return day <= 20 ? "близнецы" : "рак";       // июнь: граница 20
            case 7:  return day <= 22 ? "рак" : "лев";            // июль: граница 22
            case 8:  return day <= 22 ? "лев" : "дева";           // август: граница 22
            case 9:  return day <= 22 ? "дева" : "весы";          // сентябрь: граница 22
            case 10: return day <= 22 ? "весы" : "скорпион";      // октябрь: граница 22
            case 11: return day <= 21 ? "скорпион" : "стрелец";   // ноябрь: граница 21
            case 12: return day <= 21 ? "стрелец" : "козерог";    // декабрь: граница 21
            default: return "неизвестен";                         // месяц не распознан
        }
    }

    static String yearAnimal(int year) {
        return ANIMALS[(year - 4) % 12];
    }
}
