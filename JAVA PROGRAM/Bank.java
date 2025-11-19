
class BankAccount {
    int account_no;
    String holder_name;
    double balance;

    // Default constructor removed because it's unused

    BankAccount(int acc_no, String name, double bal) {
        account_no = acc_no;
        holder_name = name;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.print("\nSuccessfully deposited: " + amount);
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.print("\nInsufficient Balance: Try Again");
        } else {
            balance -= amount;
            System.out.print("\nAmount Withdrawn Successfully: " + amount);
        }
    }

    void display() {
        System.out.print("\n\nBank Account Details:");
        System.out.print("\nAccount Number: " + account_no);
        System.out.print("\nAccount Holder Name: " + holder_name);
        System.out.print("\nBalance: " + balance);
    }
}

public class Bank{
    public static void main(String args[]) {
        BankAccount account = new BankAccount(12345, "Krishna Upadhyay", 10000);
        account.display();
        account.deposit(2000);
        account.withdraw(25000);
        account.display();
    }
}