public class NumberPattern {
    public static void main(String[] args) {
        int n = 5; 
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (j == i && i != 1 && i != n) {
                    System.out.print(i); 
                } else if (i == n && j == n) {
                    System.out.print(5);
                } else {
                    System.out.print(1);
                }
            }
            System.out.println();
        }
    }
}
