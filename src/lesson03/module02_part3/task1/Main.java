package lesson03.module02_part3.task1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Максимум из 3 (int): " + maxOfThree(5, 9, 2));
        System.out.println("Максимум из 3 (double): " + maxOfThree(1.5, 3.7, 2.1));
        System.out.println("Максимум из 3 (String): " + maxOfThree("apple", "banana", "cherry"));
    }

    public static <T extends Comparable<T>> T maxOfThree(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }
}