import java.util.Scanner;

public class Question16_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < n && !found; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == target) { found = true; break; }
            }
        }
        System.out.println(found ? "Pair exists" : "No pair");
        sc.close();
    }
}
