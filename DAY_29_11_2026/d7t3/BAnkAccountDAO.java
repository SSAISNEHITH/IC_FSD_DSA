import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BAnkAccountDAO {

    private Connection openConnection() throws SQLException {
        return DriverManager.getConnection(
                System.getProperty("db.url"),
                System.getProperty("db.user"),
                System.getProperty("db.password"));
    }

    public boolean insertAccount(BankAccount account) throws SQLException {
        String sql = "INSERT INTO bank_accounts (accountId, customerName, accountType, balance) VALUES (?, ?, ?, ?)";
        try (Connection conn = openConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, account.getAccountId());
            stmt.setString(2, account.getCustomerName());
            stmt.setString(3, account.getAccountType());
            stmt.setDouble(4, account.getBalance());

            return stmt.executeUpdate() > 0;
        }
    }

    public BankAccount getAccountById(int accountId) throws SQLException {
        String sql = "SELECT accountId, customerName, accountType, balance FROM bank_accounts WHERE accountId = ?";
        try (Connection conn = openConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, accountId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                int id = rs.getInt("accountId");
                String name = rs.getString("customerName");
                String type = rs.getString("accountType");
                double balance = rs.getDouble("balance");

                if ("CurrentAccount".equalsIgnoreCase(type)) {
                    return new CurrentAccount(id, name, balance);
                }
                return new SavingsAccount(id, name, balance);
            }
        }
    }

    public boolean updateBalance(int accountId, double newBalance) throws SQLException {
        String sql = "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";
        try (Connection conn = openConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, newBalance);
            stmt.setInt(2, accountId);

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deposit(int accountId, double amount) throws SQLException {
        BankAccount account = getAccountById(accountId);
        if (account == null) {
            throw new IllegalArgumentException("Account not found with ID: " + accountId);
        }
        account.deposit(amount);
        return updateBalance(accountId, account.getBalance());
    }

    public boolean withdraw(int accountId, double amount) throws SQLException {
        BankAccount account = getAccountById(accountId);
        if (account == null) {
            throw new IllegalArgumentException("Account not found with ID: " + accountId);
        }
        account.withdraw(amount);
        return updateBalance(accountId, account.getBalance());
    }
}