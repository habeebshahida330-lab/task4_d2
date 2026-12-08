import java.util.Scanner;

public class Question08_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int[] a = new int[n - 1];
        System.out.print("Enter " + (n - 1) + " elements: ");
        for (int i = 0; i < n - 1; i++) a[i] = sc.nextInt();
        int missing = -1;
        for (int expected = 1; expected <= n; expected++) {
            boolean found = false;
            for (int value : a) if (value == expected) found = true;
            if (!found) { missing = expected; break; }
        }
        System.out.println(missing);
        sc.close();
    }
}
