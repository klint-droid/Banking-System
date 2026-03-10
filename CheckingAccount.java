public class CheckingAccount extends Account{
    private double issueCheckAmount;
    public CheckingAccount(double initialBalance) {
        super(initialBalance);
    }

    public boolean issueCheck(double amount){
        if(amount < 0 || amount > getBalance()){
            System.out.println("Check amount cannot be negative or exceed balance.");
            return false;
        } else {
            this.issueCheckAmount = amount;
            System.out.println("Check issued successfully.");
            System.out.println("Check amount: " + this.issueCheckAmount);
            return true;
        }
    }
    public boolean encashCheck(){
        if(issueCheckAmount <= 0){
            System.out.println("No check issued or check amount is invalid.");
            return false;
        } else {
            setBalance(getBalance() - issueCheckAmount);
            System.out.println("Check encashed successfully.");
            System.out.println("New Checking Account Balance: " + getBalance());
            issueCheckAmount = 0;
            return true;
        }
    }
}