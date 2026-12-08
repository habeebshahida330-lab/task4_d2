import java.util.Scanner;

public class Question21_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = sc.nextLine();
        System.out.print("Enter second string: ");
        String b = sc.nextLine();
        if (a.length() != b.length()) { System.out.println("Not an anagram"); sc.close(); return; }
        int[] frequency = new int[256];
        for (int i = 0; i < a.length(); i++) { frequency[a.charAt(i)]++; frequency[b.charAt(i)]--; }
        boolean anagram = true;
        for (int count : frequency) if (count != 0) { anagram = false; break; }
        System.out.println(anagram ? "Anagram" : "Not an anagram");
        sc.close();
    }
}
