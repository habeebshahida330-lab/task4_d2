import java.util.Scanner;

public class Question24_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            boolean present = false;
            for (int j = 0; j < result.length(); j++) {
                if (result.charAt(j) == s.charAt(i)) { present = true; break; }
            }
            if (!present) result.append(s.charAt(i));
        }
        System.out.println(result);
        sc.close();
    }
}
