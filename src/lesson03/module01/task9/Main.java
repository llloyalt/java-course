package lesson03.module01.task9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите размер массива:");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Введите элементы массива:");

        int sum = 0;
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }

        System.out.println("Сумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + (double) sum / size);

        System.out.print("Элементы массива: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}