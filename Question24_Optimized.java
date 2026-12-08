import java.util.Scanner;

public class Question24_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        boolean[] present = new boolean[256];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!present[c]) { present[c] = true; result.append(c); }
        }
        System.out.println(result);
        sc.close();
    }
}
