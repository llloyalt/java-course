package lesson03.module01.task6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите число от 1 до 100:");
        int n = sc.nextInt();

        if (n < 1 || n > 100) {
            System.out.println("Ошибка: число вне диапазона 1–100");
            return;
        }

        if (n % 3 == 0 && n % 5 == 0) {
            System.out.println("Fizz Buzz");
        } else if (n % 3 == 0) {
            System.out.println("Fizz");
        } else if (n % 5 == 0) {
            System.out.println("Buzz");
        } else {
            System.out.println(n);
        }
    }
}