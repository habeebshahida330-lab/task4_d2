import java.util.HashSet;
import java.util.Scanner;

public class Question14_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter first array: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter second array size: ");
        int m = sc.nextInt();
        int[] b = new int[m];
        System.out.print("Enter second array: ");
        for (int i = 0; i < m; i++) b[i] = sc.nextInt();
        HashSet<Integer> second = new HashSet<>();
        HashSet<Integer> printed = new HashSet<>();
        for (int value : b) second.add(value);
        System.out.print("Intersection: ");
        for (int value : a) {
            if (second.contains(value) && printed.add(value)) System.out.print(value + " ");
        }
        System.out.println();
        sc.close();
    }
}
