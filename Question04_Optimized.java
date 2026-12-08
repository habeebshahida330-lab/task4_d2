import java.util.Scanner;

public class Question04_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n = n < 0 ? -n : n;
        int largest = 0;
        if (n == 0) largest = 0;
        while (n > 0) {
            int digit = n % 10;
            if (digit > largest) largest = digit;
            n /= 10;
        }
        System.out.println(largest);
        sc.close();
    }
}
