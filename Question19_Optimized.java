import java.util.Scanner;

public class Question19_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int current = 0, maximum = Integer.MIN_VALUE;
        for (int value : a) {
            current = Math.max(value, current + value);
            maximum = Math.max(maximum, current);
        }
        System.out.println(maximum);
        sc.close();
    }
}
