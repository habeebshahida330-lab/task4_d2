import java.util.HashSet;
import java.util.Scanner;

public class Question06_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        HashSet<Integer> seen = new HashSet<>();
        boolean duplicate = false;
        for (int value : a) {
            if (!seen.add(value)) { duplicate = true; break; }
        }
        System.out.println(duplicate ? "Duplicates exist" : "No duplicates");
        sc.close();
    }
}
