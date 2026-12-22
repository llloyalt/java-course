package lesson03.module01.task11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите начало диапазона:");
        int from = sc.nextInt();
        System.out.println("Введите конец диапазона:");
        int to = sc.nextInt();

        System.out.println("Сумма чисел в диапазоне: " + sumRange(from, to));
    }

    static int sumRange(int from, int to) {
        int sum = 0;
        for (int i = from; i <= to; i++) {
            sum = sum + i;
        }
        return sum;
    }
}