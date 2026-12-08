import java.util.Arrays;
import java.util.Scanner;

public class Question07_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);
        int largest = a[n - 1];
        int second = Integer.MIN_VALUE;
        for (int i = n - 2; i >= 0; i--) {
            if (a[i] != largest) { second = a[i]; break; }
        }
        System.out.println(second == Integer.MIN_VALUE ? "No distinct second-largest" : second);
        sc.close();
    }
}
