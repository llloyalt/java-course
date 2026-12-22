package lesson01.task2;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите шестизначный номер билета:");

        int ticket = scanner.nextInt();

        System.out.println("Билет: " + luckyTicket(ticket));

        System.out.println("Числа Армстронга до 10 000 000:");
        for (int i = 0; i <= 10000000; i++) {
            if (isArmstrong(i)) {
                System.out.println(i);
            }
        }
    }

    static String luckyTicket(int ticket) {
        int left = ticket / 1000;
        int right = ticket % 1000;

        int sumLeft = (left / 100) + (left / 10 % 10) + (left % 10);
        int sumRight = (right / 100) + (right / 10 % 10) + (right % 10);

        return sumLeft == sumRight ? "счастливый" : "не счастливый";
    }

    static boolean isArmstrong(int number) {
        int digits = number == 0 ? 1 : 0;
        int temp = number;

        for (int t = number; t > 0; t = t / 10) {
            digits++;
        }

        int sum = 0;
        for (int t = number; t > 0; t = t / 10) {
            int digit = t % 10;
            int power = 1;
            for (int i = 0; i < digits; i++) {
                power = power * digit;
            }
            sum = sum + power;
        }

        return sum == number;
    }
}