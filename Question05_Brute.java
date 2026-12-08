import java.util.Scanner;

public class Question05_Brute {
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
        String s = String.valueOf(n);
        int[] digits = new int[s.length()];
        int sum = 0;
        for (int i = 0; i < s.length(); i++) digits[i] = s.charAt(i) - '0';
        for (int digit : digits) {
            int power = 1;
            for (int i = 0; i < digits.length; i++) power *= digit;
            sum += power;
        }
        System.out.println(sum == original ? "Armstrong number" : "Not an Armstrong number");
        sc.close();
    }
}
