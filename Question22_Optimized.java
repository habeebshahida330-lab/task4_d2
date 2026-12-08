import java.util.Scanner;

public class Question22_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        int[] frequency = new int[256];
        for (int i = 0; i < s.length(); i++) frequency[s.charAt(i)]++;
        Character result = null;
        for (int i = 0; i < s.length(); i++) {
            if (frequency[s.charAt(i)] == 1) { result = s.charAt(i); break; }
        }
        System.out.println(result == null ? "No non-repeating character" : result);
        sc.close();
    }
}
