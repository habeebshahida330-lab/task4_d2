import java.util.Scanner;
public class MainOp2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int leftPlace = 1;
        while (n / leftPlace >= 10) leftPlace *= 10;
        boolean palindrome = n >= 0;
        while (n > 0 && leftPlace > 1) {
            int first = n / leftPlace;
            int last = n % 10;
            if (first != last) {
                palindrome = false;
                break;
            }
            n = (n % leftPlace) / 10;
            leftPlace /= 100;
        }
        System.out.println(palindrome ? "Palindrome" : "Not palindrome");
        sc.close();
    }
}