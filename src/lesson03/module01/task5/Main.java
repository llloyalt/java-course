package lesson03.module01.task5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите шестизначное число:");
        int ticket = sc.nextInt();

        if (ticket < 100000 || ticket > 999999) {
            System.out.println("Ошибка: число не шестизначное");
            return;
        }

        int left = ticket / 1000;
        int right = ticket % 1000;

        int sumLeft = (left / 100) + (left / 10 % 10) + (left % 10);
        int sumRight = (right / 100) + (right / 10 % 10) + (right % 10);

        if (sumLeft == sumRight) {
            System.out.println("Счастливый билет");
        } else {
            System.out.println("Несчастливый билет");
        }
    }
}