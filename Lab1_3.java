import java.util.Scanner;

public class Lab1_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество чисел Фибоначчи: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            return;
        }

        long a = 1;
        long b = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + (i < n ? " " : ""));
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}
