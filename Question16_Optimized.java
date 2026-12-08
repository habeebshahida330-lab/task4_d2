import java.util.HashSet;
import java.util.Scanner;

public class Question16_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();
        HashSet<Integer> seen = new HashSet<>();
        boolean found = false;
        for (int value : a) {
            if (seen.contains(target - value)) { found = true; break; }
            seen.add(value);
        }
        System.out.println(found ? "Pair exists" : "No pair");
        sc.close();
    }
}
