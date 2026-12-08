import java.util.Arrays;
import java.util.Scanner;

public class Question13_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sorted array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter sorted array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int[] result = new int[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            boolean alreadyPresent = false;
            for (int j = 0; j < size; j++) if (result[j] == a[i]) alreadyPresent = true;
            if (!alreadyPresent) result[size++] = a[i];
        }
        System.out.println(Arrays.toString(Arrays.copyOf(result, size)));
        sc.close();
    }
}
