import java.util.Scanner;

public class Question04_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n = n < 0 ? -n : n;
        int[] digits = new int[String.valueOf(n).length()];
        int index = 0;
        if (n == 0) digits[index++] = 0;
        while (n > 0) {
            digits[index++] = n % 10;
            n /= 10;
        }
        int largest = digits[0];
        for (int i = 1; i < index; i++) {
            if (digits[i] > largest) largest = digits[i];
        }
        System.out.println(largest);
        sc.close();
    }
}
