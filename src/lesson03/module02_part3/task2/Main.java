package lesson03.module02_part3.task2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Минимум из 5 (int): " + minOfFive(5, 9, 2, 7, 1));
        System.out.println("Минимум из 5 (double): " + minOfFive(1.5, 3.7, 2.1, 0.5, 4.8));
    }

    public static <T extends Comparable<T>> T minOfFive(T a, T b, T c, T d, T e) {
        T min = a;
        if (b.compareTo(min) < 0) {
            min = b;
        }
        if (c.compareTo(min) < 0) {
            min = c;
        }
        if (d.compareTo(min) < 0) {
            min = d;
        }
        if (e.compareTo(min) < 0) {
            min = e;
        }
        return min;
    }
}