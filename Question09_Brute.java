import java.util.Scanner;

public class Question09_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int first = -1;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] == a[j]) { first = i; break; }
            }
            if (first >= 0) break;
        }
        System.out.println(first >= 0 ? a[first] : -1);
        sc.close();
    }
}
