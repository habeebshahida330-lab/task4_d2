import java.util.Scanner;

public class Question10_Brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter element to count: ");
        int target = sc.nextInt();
        int count = 0;
        for (int value : a) if (value == target) count++;
        System.out.println(count);
        sc.close();
    }
}
