import java.util.Scanner;

public class Question18_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n < 2) { System.out.println("Need at least two elements"); sc.close(); return; }
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int value : a) {
            if (value > largest) { second = largest; largest = value; }
            else if (value > second) second = value;
        }
        System.out.println(largest + second);
        sc.close();
    }
}
