
import java.util.ArrayList;

public class BankManager {

    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        SavingsAccount sa = new SavingsAccount("12345", "Sai", 0.02);
        CheckingAccount ca = new CheckingAccount("67890", "Gokul", 500);

        accounts.add(sa);
        accounts.add(ca);

        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }

        sa.deposit(200);
        ca.withdraw(100);

        if (sa instanceof SavingsAccount) {
            ((SavingsAccount) sa).applyInterest();
        }

        System.out.println();

        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}

