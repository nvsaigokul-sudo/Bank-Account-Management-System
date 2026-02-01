public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accNo, String holder, double overdraftLimit) {
        super(accNo, holder);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        double available = getBalance() + overdraftLimit;

        if (amount <= available) {
            setBalance(getBalance() - amount);

            if (getBalance() < 0) {
                System.out.println("Overdraft used!");
            }

            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }

    @Override
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber() +
                ", Holder: " + getAccountHolderName() +
                ", Balance: $" + String.format("%.2f", getBalance()) +
                ", Limit: $" + overdraftLimit;
    }
}
