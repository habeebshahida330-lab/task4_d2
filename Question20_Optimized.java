import java.util.Scanner;

public class Question20_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        long total = 0;
        for (int value : a) total += value;
        long left = 0;
        int result = -1;
        for (int i = 0; i < n; i++) {
            if (left == total - left - a[i]) { result = i; break; }
            left += a[i];
        }
        System.out.println(result);
        sc.close();
    }
}
