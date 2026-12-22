package lesson03.module02_part3.task4;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {4, 8, 1, 9, 2, 7};
        System.out.println("Максимум в массиве: " + maxInArray(numbers));

        String[] words = {"apple", "banana", "cherry"};
        System.out.println("Максимум в массиве строк: " + maxInArray(words));
    }

    public static <T extends Comparable<T>> T maxInArray(T[] array) {
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
}