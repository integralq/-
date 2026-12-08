import java.util.Scanner;

public class Lab1_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое неотрицательное число: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Факториал для отрицательного числа не определён.");
            return;
        }

        long factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }

        System.out.println(n + "! = " + factorial);
    }
}
