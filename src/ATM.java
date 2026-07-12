public class ATM {
    public void checkBalance(Account account) {

        System.out.println("\nCurrent Balance: ₹" + account.balance);

    }
    public void deposit(Account account, double amount) {

        account.balance += amount;

        System.out.println("₹" + amount + " deposited successfully.");
        System.out.println("Current Balance: ₹" + account.balance);

    }
    public void withdraw(Account account, double amount) {

        if (amount <= account.balance) {

            account.balance -= amount;

            System.out.println("₹" + amount + " withdrawn successfully.");
            System.out.println("Remaining Balance: ₹" + account.balance);

        } else {

            System.out.println("Insufficient Balance!");

        }
    }
}
