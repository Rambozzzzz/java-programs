class Account {
    static int totalAccounts;
    String name;
    double balance;

    static {
        System.out.println("Welcome to XYZ Bank System!");
        totalAccounts = 0;
    }

    Account(String n, double b) {
        name = n;
        balance = b;
        totalAccounts++;
    }

    static void showTotalAccounts() {
        System.out.println("Total accounts created: " + totalAccounts);
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

class BankSystem {
    public static void main(String args[]) {
        Account a1 = new Account("Anuj", 5000);
        Account a2 = new Account("Raj", 8000);
        Account a3 = new Account("Neha", 12000);

        a1.display();
        a2.display();
        a3.display();

        Account.showTotalAccounts();
    }
}
