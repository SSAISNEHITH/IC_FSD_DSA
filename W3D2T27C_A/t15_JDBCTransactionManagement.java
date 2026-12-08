import java.sql.*;
import java.util.Scanner;

class JDBCTransactionManagement {
    static final String URL = "jdbc:mysql://localhost:3306/bank_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sender account number: ");
        String senderAcc = sc.nextLine();
        System.out.print("Enter receiver account number: ");
        String receiverAcc = sc.nextLine();
        System.out.print("Enter transfer amount: ");
        double amount = sc.nextDouble();

        con.setAutoCommit(false);

        try {
            PreparedStatement checkSender = con.prepareStatement(
                "SELECT balance FROM accounts WHERE account_number = ?"
            );
            checkSender.setString(1, senderAcc);
            ResultSet rsSender = checkSender.executeQuery();

            if (!rsSender.next()) {
                throw new Exception("Sender account does not exist.");
            }
            double senderBalance = rsSender.getDouble("balance");

            PreparedStatement checkReceiver = con.prepareStatement(
                "SELECT account_id FROM accounts WHERE account_number = ?"
            );
            checkReceiver.setString(1, receiverAcc);
            ResultSet rsReceiver = checkReceiver.executeQuery();

            if (!rsReceiver.next()) {
                throw new Exception("Receiver account does not exist.");
            }

            if (amount <= 0 || senderBalance < amount) {
                throw new Exception("Insufficient balance in sender account.");
            }

            PreparedStatement deductPs = con.prepareStatement(
                "UPDATE accounts SET balance = balance - ? WHERE account_number = ?"
            );
            deductPs.setDouble(1, amount);
            deductPs.setString(2, senderAcc);
            int rows1 = deductPs.executeUpdate();

            PreparedStatement addPs = con.prepareStatement(
                "UPDATE accounts SET balance = balance + ? WHERE account_number = ?"
            );
            addPs.setDouble(1, amount);
            addPs.setString(2, receiverAcc);
            int rows2 = addPs.executeUpdate();

            if (rows1 > 0 && rows2 > 0) {
                con.commit();
                System.out.println("Transfer successful! Transaction committed.");
            } else {
                con.rollback();
                System.out.println("Transfer failed! Transaction rolled back.");
            }
        } catch (Exception e) {
            con.rollback();
            System.out.println("Error: " + e.getMessage() + " Transaction rolled back.");
        } finally {
            con.setAutoCommit(true);
            con.close();
            sc.close();
        }
    }
}
