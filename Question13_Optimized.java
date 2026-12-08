import java.util.Arrays;
import java.util.Scanner;

public class Question13_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sorted array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter sorted array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n == 0) { System.out.println("[]"); sc.close(); return; }
        int write = 1;
        for (int read = 1; read < n; read++) {
            if (a[read] != a[write - 1]) a[write++] = a[read];
        }
        System.out.println(Arrays.toString(Arrays.copyOf(a, write)));
        sc.close();
    }
}
