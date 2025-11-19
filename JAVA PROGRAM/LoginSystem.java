import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPassword = 4545;
        int attempts = 3;
        boolean accessGranted = false;

        for (int i = 1; i <= attempts; i++) {
            System.out.print("Enter password: ");
            int enteredPassword = sc.nextInt();

            if (enteredPassword == correctPassword) {
                accessGranted = true;
                break;
            } else {
                System.out.println("Wrong password. Attempts left: " + (attempts - i));
            }
        }

        if (accessGranted) {
            System.out.println("Access granted.");
        } else {
            System.out.println("You are locked out.");
        }
    }
}




