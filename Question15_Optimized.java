import java.util.Arrays;
import java.util.Scanner;

public class Question15_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter first sorted array: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter second size: ");
        int m = sc.nextInt();
        int[] b = new int[m];
        System.out.print("Enter second sorted array: ");
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        int[] merged = new int[n + m];
        int i = 0, j = 0, k = 0;
        while (i < n && j < m) merged[k++] = a[i] <= b[j] ? a[i++] : b[j++];
        while (i < n) merged[k++] = a[i++];
        while (j < m) merged[k++] = b[j++];
        System.out.println(Arrays.toString(merged));
        sc.close();
    }
}
