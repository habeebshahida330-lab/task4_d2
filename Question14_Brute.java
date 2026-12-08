import java.util.ArrayList;
import java.util.Scanner;

public class Question14_Brute {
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
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            boolean used = false;
            for (int value : result) if (value == a[i]) used = true;
            if (used) continue;
            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) { result.add(a[i]); break; }
            }
        }
        System.out.println(result);
        sc.close();
    }
}
