import java.util.Scanner;

public class Lab2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество строк: ");
        int rows = scanner.nextInt();

        System.out.print("Введите количество столбцов: ");
        int cols = scanner.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Размеры матрицы должны быть положительными.");
            scanner.close();
            return;
        }

        int[][] matrix = new int[rows][cols];
        System.out.println("Введите элементы матрицы построчно:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        scanner.close();

        int count = countSaddlePoints(matrix);
        System.out.println("Количество седловых точек: " + count);
    }

    public static int countSaddlePoints(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] rowMin = new int[rows];
        int[] colMax = new int[cols];

        for (int i = 0; i < rows; i++) {
            rowMin[i] = matrix[i][0];
            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < rowMin[i]) {
                    rowMin[i] = matrix[i][j];
                }
            }
        }

        for (int j = 0; j < cols; j++) {
            colMax[j] = matrix[0][j];
            for (int i = 1; i < rows; i++) {
                if (matrix[i][j] > colMax[j]) {
                    colMax[j] = matrix[i][j];
                }
            }
        }

        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == rowMin[i] && matrix[i][j] == colMax[j]) {
                    count++;
                }
            }
        }

        return count;
    }
}
}