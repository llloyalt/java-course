package lesson03.module02_part1.task4;

import java.util.Scanner;

public class Fraction {
    private int numerator;
    private int denominator;

    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите числитель:");
        numerator = sc.nextInt();
        System.out.println("Введите знаменатель:");
        denominator = sc.nextInt();

        if (denominator == 0) {
            System.out.println("Знаменатель не может быть равен нулю, установлено 1");
            denominator = 1;
        }
    }

    public void output() {
        System.out.println(numerator + "/" + denominator);
    }

    public int getNumerator() { return numerator; }
    public void setNumerator(int numerator) { this.numerator = numerator; }
    public int getDenominator() { return denominator; }
    public void setDenominator(int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю");
        }
        this.denominator = denominator;
    }

    public Fraction add(Fraction other) {
        Fraction result = new Fraction();
        result.numerator = this.numerator * other.denominator
                + other.numerator * this.denominator;
        result.denominator = this.denominator * other.denominator;
        return result;
    }

    public Fraction subtract(Fraction other) {
        Fraction result = new Fraction();
        result.numerator = this.numerator * other.denominator
                - other.numerator * this.denominator;
        result.denominator = this.denominator * other.denominator;
        return result;
    }

    public Fraction multiply(Fraction other) {
        Fraction result = new Fraction();
        result.numerator = this.numerator * other.numerator;
        result.denominator = this.denominator * other.denominator;
        return result;
    }

    public Fraction divide(Fraction other) {
        if (other.numerator == 0) {
            throw new IllegalArgumentException("Деление на ноль невозможно");
        }
        Fraction result = new Fraction();
        result.numerator = this.numerator * other.denominator;
        result.denominator = this.denominator * other.numerator;
        return result;
    }
}