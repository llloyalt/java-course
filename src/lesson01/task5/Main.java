package lesson01.task5;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите количество строк:");
        int rows = scanner.nextInt();

        System.out.println("Введите количество столбцов:");
        int cols = scanner.nextInt();

        int[][] matrix = fillMatrix(scanner, rows, cols);

        System.out.println("Исходная матрица:");
        System.out.println(matrixToString(matrix));

        System.out.println("Введите номер строки для удаления (от 0 до " + (rows - 1) + "):");
        int rowToDelete = scanner.nextInt();

        int[][] newMatrix = deleteRow(matrix, rowToDelete);

        System.out.println("Матрица после удаления:");
        System.out.println(matrixToString(newMatrix));
    }

    static int[][] fillMatrix(Scanner scanner, int rows, int cols) {
        int[][] matrix = new int[rows][cols];
        System.out.println("Введите элементы матрицы:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }
        return matrix;
    }

    static String matrixToString(int[][] matrix) {
        String result = "";
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                result = result + matrix[i][j] + " ";
            }
            result = result + "\n";
        }
        return result;
    }

    static int[][] deleteRow(int[][] matrix, int rowToDelete) {
        int[][] result = new int[matrix.length - 1][matrix[0].length];
        int newRow = 0;

        for (int i = 0; i < matrix.length; i++) {
            if (i != rowToDelete) {
                for (int j = 0; j < matrix[i].length; j++) {
                    result[newRow][j] = matrix[i][j];
                }
                newRow++;
            }
        }
        return result;
    }
}