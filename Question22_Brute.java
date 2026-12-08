import java.util.Scanner;

public class Question22_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        Character result = null;
        for (int i = 0; i < s.length(); i++) {
            int count = 0;
            for (int j = 0; j < s.length(); j++) if (s.charAt(i) == s.charAt(j)) count++;
            if (count == 1) { result = s.charAt(i); break; }
        }
        System.out.println(result == null ? "No non-repeating character" : result);
        sc.close();
    }
}
