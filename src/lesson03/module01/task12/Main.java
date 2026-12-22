package lesson03.module01.task12;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите размер массива:");
        int size = sc.nextInt();

        int[] arr = new int[size];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        long[] factorials = factorialsOfArray(arr);

        System.out.print("Факториалы элементов: ");
        for (int i = 0; i < factorials.length; i++) {
            System.out.print(factorials[i] + " ");
        }
        System.out.println();
    }

    static long[] factorialsOfArray(int[] arr) {
        long[] result = new long[arr.length];

        for (int i = 0; i < arr.length; i++) {
            long fact = 1;
            for (int j = 1; j <= arr[i]; j++) {
                fact = fact * j;
            }
            result[i] = fact;
        }

        return result;
    }
}