import java.util.Scanner;

public class Lab1_5_15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите три целых числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (a < b && b < c) {
            System.out.println((a * 2) + " " + (b * 2) + " " + (c * 2));
        } else {
            System.out.println((-a) + " " + (-b) + " " + (-c));
        }
    }
}
