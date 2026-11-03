```java
import java.util.Scanner;

/*
 * MenuDemo: shows how to build a menu using a while loop.
 * Example used: a simple bank account (deposit, withdraw, check balance).
 */
public class MenuDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double balance = 1000.0;   // starting balance
        boolean running = true;    // loop control flag

        // The menu keeps repeating until the user chooses Exit
        while (running) {

            // 1. Show the menu
            System.out.println();
            System.out.println("===== BANK MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // 2. Read the choice
            int choice = sc.nextInt();

            // 3. Act on the choice
            switch (choice) {
                case 1:
                    System.out.println("Current balance: " + balance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double dep = sc.nextDouble();
                    if (dep > 0) {
                        balance = balance + dep;
                        System.out.println("Deposited. New balance: " + balance);
                    } else {
                        System.out.println("Amount must be more than 0.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double wd = sc.nextDouble();
                    if (wd <= 0) {
                        System.out.println("Amount must be more than 0.");
                    } else if (wd > balance) {
                        System.out.println("Not enough balance.");
                    } else {
                        balance = balance - wd;
                        System.out.println("Withdrawn. New balance: " + balance);
                    }
                    break;

                case 4:
                    System.out.println("Thank you. Goodbye!");
                    running = false;   // this stops the while loop
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1 to 4.");
            }
        }

        sc.close();
    }
}
```

