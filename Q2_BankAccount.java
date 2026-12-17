class BankAccount {
    int accountNumber;
    double balance;
    static double interestRate = 6.0;

    BankAccount(int acc, double bal) {
        accountNumber = acc;
        balance = bal;
    }

    static void setInterestRate(double rate) {
        interestRate = rate;
    }

    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);

        System.out.println("Before Rate Change:");
        a1.display();
        a2.display();

        setInterestRate(8.0);

        System.out.println("\nAfter Rate Change:");
        a1.display();
        a2.display();
    }
}
