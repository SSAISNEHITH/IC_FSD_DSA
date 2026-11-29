public class CurrentAccount extends BankAccount {
    double INTEREST_RATE = 0.0; 
    public CurrentAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, "CurrentAccount", balance);
    }
    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}