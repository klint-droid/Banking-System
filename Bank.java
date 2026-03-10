import java.util.Scanner;
public class Bank{
    static int choice;
    public static void main(String[] args){
        SavingsAccount accountSavings = new SavingsAccount(1000);
        CheckingAccount accountCheck = new CheckingAccount(1000);

        Scanner scanner = new Scanner(System.in);
        
        do{
            accountSavings.addInterestRate(0.01);
            System.out.println("\n==========================\n1. Deposit\n2. Withdraw\n3. Issue Check\n4. Encash Check\n5. View Balance\n6. Exit\n========================\nChoice:");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Savings Account Balance: " + accountSavings.getBalance());
                    System.out.println("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    accountSavings.deposit(depositAmount);
                    break;
                
                case 2:
                    System.out.println("Current Savings Account Balance: " + accountSavings.getBalance());
                    System.out.println("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    accountSavings.withdraw(withdrawAmount);
                    break;
                
                case 3:
                    System.out.println("Current Checking Account Balance: " + accountCheck.getBalance());
                    System.out.println("Enter amount to issue check: ");
                    double checkAmount = scanner.nextDouble();
                    accountCheck.issueCheck(checkAmount);
                    break;
                
                case 4:
                    System.out.println("Encash check: ");
                    accountCheck.encashCheck();
                    break;
                
                case 5:
                    System.out.println("Savings Account Balance: " + accountSavings.getBalance() + "\nChecking Account Balance: " + accountCheck.getBalance());
                    break;
                
                case 6:
                    System.out.println("Goodbye!");
                    break;
                default:
                    break;
            }

        } while(choice != 6);
    }
}