import java.util.HashSet;
import java.util.Scanner;

public class Question17_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter difference K: ");
        int k = sc.nextInt();
        HashSet<Integer> values = new HashSet<>();
        for (int value : a) values.add(value);
        boolean found = false;
        if (k == 0) {
            HashSet<Integer> seen = new HashSet<>();
            for (int value : a) if (!seen.add(value)) { found = true; break; }
        } else {
            for (int value : values) {
                if (values.contains(value + k) || values.contains(value - k)) { found = true; break; }
            }
        }
        System.out.println(found ? "Pair exists" : "No pair");
        sc.close();
    }
}
