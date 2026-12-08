import java.util.Scanner;

public class Question25_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        int left = 0, right = s.length() - 1;
        boolean palindrome = true;
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) { palindrome = false; break; }
        }
        System.out.println(palindrome ? "Palindrome" : "Not palindrome");
        sc.close();
    }
}
