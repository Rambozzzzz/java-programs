import java.util.Scanner;

public class secondlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("Need at least 2 numbers!");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int first = Math.max(arr[0], arr[1]);
        int second = Math.min(arr[0], arr[1]);

        for (int i = 2; i < n; i++) {
            if (arr[i] > first) {
                second = first;
                first = arr[i];
            } else if (arr[i] > second && arr[i] != first) {
                second = arr[i];
            }
        }

        if (first == second) {
            System.out.println("No second largest element (all numbers same).");
        } else {
            System.out.println("Second Largest Element is: " + second);
        }

        sc.close();
    }
}
