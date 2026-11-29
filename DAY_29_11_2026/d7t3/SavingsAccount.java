public class SavingsAccount extends BankAccount {
    double INTEREST_RATE = 0.05; 
    public SavingsAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, "SavingsAccount", balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}