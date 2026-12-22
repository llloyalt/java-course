package lesson03.module02_part3.task6;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {4, 8, 1, 9, 2, 7};
        Integer[] sorted = sortArray(numbers.clone());

        System.out.print("Отсортированный массив: ");
        for (int i = 0; i < sorted.length; i++) {
            System.out.print(sorted[i] + " ");
        }
        System.out.println();

        String[] words = {"banana", "apple", "cherry"};
        String[] sortedWords = sortArray(words.clone());

        System.out.print("Отсортированные строки: ");
        for (int i = 0; i < sortedWords.length; i++) {
            System.out.print(sortedWords[i] + " ");
        }
        System.out.println();
    }

    public static <T extends Comparable<T>> T[] sortArray(T[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        return array;
    }
}