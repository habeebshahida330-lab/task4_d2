import java.util.Scanner;

public class Question08_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int[] a = new int[n - 1];
        System.out.print("Enter " + (n - 1) + " elements: ");
        for (int i = 0; i < n - 1; i++) a[i] = sc.nextInt();
        long sum = (long) n * (n + 1) / 2;
        for (int value : a) sum -= value;
        System.out.println(sum);
        sc.close();
    }
}
