import java.util.Scanner;

public class Question17_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter difference K: ");
        int k = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n; j++) {
                if (Math.abs(a[i] - a[j]) == k) { found = true; break; }
            }
        }
        System.out.println(found ? "Pair exists" : "No pair");
        sc.close();
    }
}
