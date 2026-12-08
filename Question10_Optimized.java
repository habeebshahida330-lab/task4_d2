import java.util.HashMap;
import java.util.Scanner;

public class Question10_Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Enter array elements: ");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for (int value : a) frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        System.out.print("Enter element to count: ");
        int target = sc.nextInt();
        System.out.println(frequency.getOrDefault(target, 0));
        sc.close();
    }
}
