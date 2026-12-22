package lesson03.module01.task4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите количество часов (0–23):");
        int h = sc.nextInt();

        if (h >= 0 && h < 6) {
            System.out.println("Good Night");
        } else if (h >= 6 && h < 13) {
            System.out.println("Good Morning");
        } else if (h >= 13 && h < 17) {
            System.out.println("Good Day");
        } else if (h >= 17 && h < 24) {
            System.out.println("Good Evening");
        } else {
            System.out.println("Ошибка: часы должны быть от 0 до 23");
        }
    }
}