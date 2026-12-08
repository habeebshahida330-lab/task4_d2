import java.util.Scanner;

public class Question06_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        boolean duplicate = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) { duplicate = true; break; }
            }
            if (duplicate) break;
        }
        System.out.println(duplicate ? "Duplicates exist" : "No duplicates");
        sc.close();
    }
}
