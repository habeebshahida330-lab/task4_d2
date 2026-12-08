import java.util.Scanner;

public class Question25_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        String reversed = new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(reversed) ? "Palindrome" : "Not palindrome");
        sc.close();
    }
}
