import java.util.Scanner;

public class Question07_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int value : a) {
            if (value > largest) { second = largest; largest = value; }
            else if (value > second && value != largest) second = value;
        }
        System.out.println(second == Integer.MIN_VALUE ? "No distinct second-largest" : second);
        sc.close();
    }
}
