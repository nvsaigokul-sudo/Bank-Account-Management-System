public class SavingsAccount extends BankAccount {

    private double interestRate;

    public SavingsAccount(String accNo, String holder, double interestRate) {
        super(accNo, holder);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
        System.out.println("Interest applied: $" + interest);
    }

    @Override
    public String getAccountDetails() {
        return "Savings Account #" + getAccountNumber() +
                ", Holder: " + getAccountHolderName() +
                ", Balance: $" + String.format("%.2f", getBalance()) +
                ", Rate: " + (interestRate * 100) + "%";
    }
}

