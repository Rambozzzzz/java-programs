public class numberssss {
    public static void main(String[] args) {
        int[] numbers = {12, -4, 7, -9, 15, 3};
        int i = 0;

        do {
            if (numbers[i] >= 0) {
                System.out.println(numbers[i]);
                if (numbers[i] % 2 == 0) break;
            }
            i++;
        } while (i < numbers.length);
    }
}
