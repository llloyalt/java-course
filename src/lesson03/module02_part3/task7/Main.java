package lesson03.module02_part3.task7;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 4, 7, 8, 9};
        int index = binarySearch(numbers, 7);

        System.out.println("Индекс элемента 7: " + index);

        if (index != -1) {
            System.out.println("Найденное значение: " + numbers[index]);
        } else {
            System.out.println("Элемент не найден");
        }
    }

    public static <T extends Comparable<T>> int binarySearch(T[] array, T key) {
        int left = 0;
        int right = array.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int cmp = array[mid].compareTo(key);

            if (cmp == 0) {
                return mid;
            }
            if (cmp < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}