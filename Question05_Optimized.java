import java.util.Scanner;

public class Question05_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int original = n;
        if (n < 0) {
            System.out.println("Not an Armstrong number");
            sc.close();
            return;
        }
        int temp = n, digits = 0;
        while (temp > 0) { digits++; temp /= 10; }
        temp = n;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 0; i < digits; i++) power *= digit;
            sum += power;
            temp /= 10;
        }
        System.out.println(sum == original ? "Armstrong number" : "Not an Armstrong number");
        sc.close();
    }
}
