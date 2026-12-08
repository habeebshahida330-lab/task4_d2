import java.util.Arrays;
import java.util.Scanner;

public class Question11_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int[] result = new int[n];
        int index = 0;
        for (int value : a) if (value != 0) result[index++] = value;
        while (index < n) result[index++] = 0;
        System.out.println(Arrays.toString(result));
        sc.close();
    }
}
