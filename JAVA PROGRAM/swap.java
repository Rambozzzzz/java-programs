import java.util.Scanner;

class SimpleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = new int[8];

        System.out.println("Enter 8 numbers:");
        for (int i = 0; i < 8; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < 8; i++) {
            for (int j = i + 1; j < 8; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("Numbers in Increasing Order:");
        for (int i = 0; i < 8; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
