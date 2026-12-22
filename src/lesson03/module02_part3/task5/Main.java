package lesson03.module02_part3.task5;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {4, 8, 1, 9, 2, 7};
        System.out.println("Минимум в массиве: " + minInArray(numbers));

        String[] words = {"apple", "banana", "cherry"};
        System.out.println("Минимум в массиве строк: " + minInArray(words));
    }

    public static <T extends Comparable<T>> T minInArray(T[] array) {
        T min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(min) < 0) {
                min = array[i];
            }
        }
        return min;
    }
}