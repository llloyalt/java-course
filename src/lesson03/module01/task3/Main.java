package lesson03.module01.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите четырёхзначное число:");
        int num = sc.nextInt();

        int d1 = num / 1000;
        int d2 = (num / 100) % 10;
        int d3 = (num / 10) % 10;
        int d4 = num % 10;

        System.out.println("Перевёрнутое число: " + d4 + d3 + d2 + d1);
    }
}