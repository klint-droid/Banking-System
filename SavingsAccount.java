public class SavingsAccount extends Account {
    private double interestRate;
    public double getRate(){
        return interestRate;
    }

    public void setRate(double rate){
        if(rate < 0){
            System.out.println("Interest rate cannot be negative.");
        } else {
            this.interestRate = rate;
        }
    }
    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    public void addInterestRate(double rate){
        double newBalance = getBalance() + getRate() * getBalance();;
        setBalance(newBalance);
    }
}