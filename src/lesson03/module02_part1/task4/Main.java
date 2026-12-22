package lesson03.module02_part1.task4;

public class Main {
    public static void main(String[] args) {
        Fraction f1 = new Fraction();
        f1.input();

        Fraction f2 = new Fraction();
        f2.input();

        System.out.print("Сложение: ");
        f1.add(f2).output();

        System.out.print("Вычитание: ");
        f1.subtract(f2).output();

        System.out.print("Умножение: ");
        f1.multiply(f2).output();

        System.out.print("Деление: ");
        f1.divide(f2).output();
    }
}