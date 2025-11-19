public class Bankappl {
    long accountNumber;
    String accountHolderName;
    float accountBalance;

    void openAccount(long accNum, String accHolder) {
        accountNumber = accNum;
        accountHolderName = accHolder;
        accountBalance = 100000;
    }

    void deposit(float amount) {
        if (amount > 0) {
            accountBalance += amount;
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(float amount) {
        if (amount > 0 && amount <= accountBalance) {
            accountBalance -= amount;
        } else {
            System.out.println("Invalid or insufficient funds for withdrawal.");
        }
    }

    float checkBalance() {
        return accountBalance;
    }

    public static void main(String args[]) {
    Bankappl account = new Bankappl();
    account.openAccount(2442010084L, "Anuj");
    account.deposit(5000);
    account.withdraw(2000);
    float balance = account.checkBalance();
    System.out.println("Account Holder Name: " + account.accountHolderName);
    System.out.println("Account Number: " + account.accountNumber);
    System.out.println("Account Balance: " + balance);
}
}