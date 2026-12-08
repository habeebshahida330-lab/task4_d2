import java.util.Scanner;

public class Question21_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = sc.nextLine();
        System.out.print("Enter second string: ");
        String b = sc.nextLine();
        boolean anagram = a.length() == b.length();
        boolean[] used = new boolean[b.length()];
        if (anagram) {
            for (int i = 0; i < a.length(); i++) {
                boolean matched = false;
                for (int j = 0; j < b.length(); j++) {
                    if (!used[j] && a.charAt(i) == b.charAt(j)) { used[j] = true; matched = true; break; }
                }
                if (!matched) { anagram = false; break; }
            }
        }
        System.out.println(anagram ? "Anagram" : "Not an anagram");
        sc.close();
    }
}
