import java.util.Arrays;
import java.util.Scanner;

public class Question11_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int position = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] != 0) {
                int temp = a[position]; a[position] = a[i]; a[i] = temp;
                position++;
            }
        }
        System.out.println(Arrays.toString(a));
        sc.close();
    }
}
