import java.util.Scanner;

public class SimpleATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double balance = 1000.00;
        String pin = "4567";
        boolean pinAuthenticated = false;
        int choice = 0;

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter your PIN: ");
            String enteredPin = input.nextLine();

            if (enteredPin.equals(pin)) {
                pinAuthenticated = true;
                break;
            } 
            else {
                System.out.println("Incorrect PIN. Attempts left: " + (3 - attempt));
            }
        }

        if (!pinAuthenticated) {
            System.out.println("Too many failed attempts. Card locked.");
            input.close();
            return;
        }

            int attempt = 1; 
          while(attempt <= 3) {
              attempt++;
            
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Balance: ₦" + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = input.nextDouble();

                    if (deposit > 0) {
                        balance += deposit;
                        System.out.println("Deposit successful! New balance: ₦" + balance);
                    } else {
                        System.out.println("Invalid amount. Please enter more than ₦0.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = input.nextDouble();

                    if (withdraw <= 0) {
                        System.out.println("Invalid amount. Please enter more than ₦0.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient funds.");
                    } else {
                        balance -= withdraw;
                        System.out.println("Withdrawal successful! New balance: ₦" + balance);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for banking with us. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1, 2, 3, or 4.");
                    break;
            }
        }

        input.close();
    }
}

