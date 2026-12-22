package lesson01.task4;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = new int[10];
        System.out.println("Введите 10 чисел от -10 до 10:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.println("Исходный массив: " + arrayToString(arr));

        double avg = average(arr);
        System.out.println("Среднее: " + avg);

        int[] less = lessThanAverage(arr, avg);
        System.out.println("Элементы меньше среднего (отсортированы): " + arrayToString(sortArray(less)));
    }

    static double average(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return (double) sum / arr.length;
    }

    static int[] lessThanAverage(int[] arr, double avg) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < avg) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < avg) {
                result[index] = arr[i];
                index++;
            }
        }
        return result;
    }

    static int[] sortArray(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    static String arrayToString(int[] arr) {
        String result = "";
        for (int i = 0; i < arr.length; i++) {
            result = result + arr[i] + " ";
        }
        return result;
    }
}