import java.util.Scanner;

public class Question18_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int maximum = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                maximum = Math.max(maximum, a[i] + a[j]);
            }
        }
        System.out.println(n < 2 ? "Need at least two elements" : maximum);
        sc.close();
    }
}
