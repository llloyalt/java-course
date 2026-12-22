package lesson01.task1;
import java.util.Scanner;

public class Main {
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
            case 1:  return day <= 19 ? "козерог" : "водолей";
            case 2:  return day <= 18 ? "водолей" : "рыбы";
            case 3:  return day <= 20 ? "рыбы" : "овен";
            case 4:  return day <= 19 ? "овен" : "телец";
            case 5:  return day <= 20 ? "телец" : "близнецы";
            case 6:  return day <= 20 ? "близнецы" : "рак";
            case 7:  return day <= 22 ? "рак" : "лев";
            case 8:  return day <= 22 ? "лев" : "дева";
            case 9:  return day <= 22 ? "дева" : "весы";
            case 10: return day <= 22 ? "весы" : "скорпион";
            case 11: return day <= 21 ? "скорпион" : "стрелец";
            case 12: return day <= 21 ? "стрелец" : "козерог";
            default: return "неизвестен";
        }
    }

    static String yearAnimal(int year) {
        return ANIMALS[(year - 4) % 12];
    }
}