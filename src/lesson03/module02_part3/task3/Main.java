package lesson03.module02_part3.task3;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {4, 8, 1, 9, 2, 7};
        System.out.println("Среднее арифметическое: " + average(numbers));

        Double[] doubles = {1.5, 2.5, 3.5};
        System.out.println("Среднее арифметическое (double): " + average(doubles));
    }

    public static <T extends Number> double average(T[] array) {
        double sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i].doubleValue();
        }
        return sum / array.length;
    }
}