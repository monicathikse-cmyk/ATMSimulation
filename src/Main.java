
    import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // Create Account Object
            Account account = new Account(123456, 1234, 10000);

            // Create ATM Object
            ATM atm = new ATM();

            // PIN Verification
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin != account.pin) {
                System.out.println("Invalid PIN!");
                return;
            }

            while (true) {

                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        atm.checkBalance(account);
                        break;

                    case 2:

                        System.out.print("Enter amount to deposit: ");
                        double depositAmount = sc.nextDouble();

                        atm.deposit(account, depositAmount);
                        break;

                    case 3:

                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmount = sc.nextDouble();

                        atm.withdraw(account, withdrawAmount);
                        break;

                    case 4:

                        System.out.println("Thank you for using our ATM!");
                        sc.close();
                        return;

                    default:

                        System.out.println("Invalid Choice! Please try again.");
                }
            }
        }
    }


