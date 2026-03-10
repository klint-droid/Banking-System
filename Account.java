public class Account {

    private double balance;
    public Account(double initialBalance){
         setBalance(initialBalance);
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double amount){
        if(amount < 0){
            System.out.println("Amount cannot be negative.");
        } else {
            this.balance = amount;
        }
    }

    public void deposit(double amount){
        if(amount < 0){
            System.out.println("Deposit amount cannot be negative.");
        } else {
            this.balance += amount;
            System.out.println("Deposit successful.");
            System.out.println("New balance: " + getBalance());
        }
    }

    public void withdraw(double amount){
        if(amount < 0 || amount > getBalance()){
            System.out.println("Withdrawal amount cannot be negative or exceed balance.");
        } else {
            this.balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("New balance: " + getBalance());
        }
    }
}