import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        BankAccountDAO dao = new BankAccountDAO();

        try {
            // 1. Insert Savings and Current accounts
            BankAccount savings = new SavingsAccount(101, "Ananya Sharma", 25000.0);
            BankAccount current = new CurrentAccount(102, "Rohan Verma", 50000.0);

            dao.insertAccount(savings);
            dao.insertAccount(current);

            // 2. Retrieve and display account details
            BankAccount fetchedSavings = dao.getAccountById(101);
            if (fetchedSavings != null) {
                fetchedSavings.displayAccountInfo();
            }

            // 3. Deposit and update DB balance
            dao.deposit(101, 5000.0);
            fetchedSavings = dao.getAccountById(101);
            if (fetchedSavings != null) {
                System.out.println("After ₹5,000.00 deposit:");
                fetchedSavings.displayAccountInfo();
            }

            // 4. Withdraw and update DB balance
            dao.withdraw(102, 12000.0);
            BankAccount fetchedCurrent = dao.getAccountById(102);
            if (fetchedCurrent != null) {
                System.out.println("After ₹12,000.00 withdrawal:");
                fetchedCurrent.displayAccountInfo();
            }

        } catch (SQLException | IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}