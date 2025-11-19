import java.util.Scanner;

public class TicketPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m, c, p, a, tpi;
        boolean isMember = false;

        System.out.println("Enter the no. of members:");
        m = sc.nextInt();

        System.out.println("Enter the no. of children:");
        c = sc.nextInt();

        System.out.println("Enter the no. of senior citizens:");
        p = sc.nextInt();

        a = m - (c + p);

        System.out.println("Are you a member? (true/false):");
        isMember = sc.nextBoolean();

        tpi = a * 10 + c * 5 + p * 7;

        if (isMember == true) {
            tpi -= 2 * (a + c + p); 
        }

        System.out.println("Total ticket price is: $" + tpi);
    }
}
