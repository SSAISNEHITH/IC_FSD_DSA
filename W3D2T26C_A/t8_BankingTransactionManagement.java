import java.sql.*;
import java.util.Scanner;

class BankingTransactionManagement {
    static final String URL = "jdbc:mysql://localhost:3306/bank_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Create Bank Account");
            System.out.println("2. Display All Accounts");
            System.out.println("3. Search Account by Account Number");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter account holder name: ");
                String holder = sc.nextLine();
                System.out.print("Enter account number: ");
                String accNo = sc.nextLine();
                System.out.print("Enter initial balance: ");
                double bal = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO accounts (account_holder, account_number, balance) VALUES (?, ?, ?)"
                );
                ps.setString(1, holder);
                ps.setString(2, accNo);
                ps.setDouble(3, bal);
                ps.executeUpdate();
                System.out.println("Bank account created successfully.");
            } else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM accounts");
                while (rs.next()) {
                    System.out.println(rs.getInt("account_id") + " | " + rs.getString("account_holder") + " | " +
                        rs.getString("account_number") + " | " + rs.getBigDecimal("balance"));
                }
            } else if (ch == 3) {
                System.out.print("Enter account number: ");
                String accNo = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM accounts WHERE account_number = ?");
                ps.setString(1, accNo);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    System.out.println(rs.getInt("account_id") + " | " + rs.getString("account_holder") + " | " +
                        rs.getString("account_number") + " | " + rs.getBigDecimal("balance"));
                } else {
                    System.out.println("Account not found.");
                }
            } else if (ch == 4) {
                System.out.print("Enter account number: ");
                String accNo = sc.nextLine();
                System.out.print("Enter deposit amount: ");
                double amt = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE account_number = ?"
                );
                ps.setDouble(1, amt);
                ps.setString(2, accNo);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Amount deposited successfully." : "Account not found.");
            } else if (ch == 5) {
                System.out.print("Enter account number: ");
                String accNo = sc.nextLine();
                System.out.print("Enter withdrawal amount: ");
                double amt = sc.nextDouble();

                PreparedStatement checkPs = con.prepareStatement("SELECT balance FROM accounts WHERE account_number = ?");
                checkPs.setString(1, accNo);
                ResultSet rs = checkPs.executeQuery();
                if (rs.next()) {
                    double currentBal = rs.getDouble("balance");
                    if (amt > currentBal) {
                        System.out.println("Insufficient balance! Available balance: " + currentBal);
                    } else {
                        PreparedStatement updatePs = con.prepareStatement(
                            "UPDATE accounts SET balance = balance - ? WHERE account_number = ?"
                        );
                        updatePs.setDouble(1, amt);
                        updatePs.setString(2, accNo);
                        updatePs.executeUpdate();
                        System.out.println("Withdrawal successful. Remaining balance: " + (currentBal - amt));
                    }
                } else {
                    System.out.println("Account not found.");
                }
            } else if (ch == 6) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
