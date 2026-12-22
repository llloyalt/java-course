package lesson01.task3;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите количество ярусов:");
        int tiers = scanner.nextInt();

        System.out.println("Введите высоту верхнего яруса:");
        int topHeight = scanner.nextInt();

        System.out.println(tree(tiers, topHeight));
    }

    static String tree(int tiers, int topHeight) {
        String result = "";
        int maxWidth = topHeight * 2 - 1 + (tiers - 1) * 2;

        for (int t = 0; t < tiers; t++) {
            int height = topHeight + t;
            int stars = 1 + t * 2;

            for (int row = 0; row < height; row++) {
                int spaces = (maxWidth - stars) / 2;

                for (int s = 0; s < spaces; s++) {
                    result = result + " ";
                }
                for (int st = 0; st < stars; st++) {
                    result = result + "*";
                }

                result = result + "\n";
                stars = stars + 2;
            }
        }
        return result;
    }
}