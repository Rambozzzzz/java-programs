class ArrayGreatestSmallest {
    public static void main(String[] ar) {
        int a[][] = { {10, 20, 30}, {40, 50, 60}, {70, 80, 90} };
        int b[][] = { {90, 80, 70}, {60, 50, 40}, {30, 20, 10} };

        System.out.println("Array A:");
        for (int[] row : a) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        System.out.println("Array B:");
        for (int[] row : b) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        int greatest = a[0][0];
        int smallest = a[0][0];


        for (int[] row : a) {
            for (int value : row) {
                if (value > greatest) {
                    greatest = value;
                }
                if (value < smallest) {
                    smallest = value;
                }
            }
        }

        for (int[] row : b) {
            for (int value : row) {
                if (value > greatest) {
                    greatest = value;
                }
                if (value < smallest) {
                    smallest = value;
                }
            }
        }

        System.out.println("Greatest element: " + greatest);
        System.out.println("Smallest element: " + smallest);
    }
}
