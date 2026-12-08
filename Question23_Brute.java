import java.util.Scanner;

public class Question23_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().toLowerCase();
        char[] vowels = {'a', 'e', 'i', 'o', 'u'};
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            for (char vowel : vowels) if (s.charAt(i) == vowel) count++;
        }
        System.out.println(count);
        sc.close();
    }
}
