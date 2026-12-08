import java.sql.*;
import java.util.Scanner;

class VehicleServiceManagement {
    static final String URL = "jdbc:mysql://localhost:3306/vehicle_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Register Vehicle Service Request");
            System.out.println("2. Display All Service Records");
            System.out.println("3. Search by Vehicle Number");
            System.out.println("4. Update Service Status");
            System.out.println("5. Update Service Charges");
            System.out.println("6. Delete Completed Service Records");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter customer name: ");
                String customer = sc.nextLine();
                System.out.print("Enter vehicle number: ");
                String vehicleNo = sc.nextLine();
                System.out.print("Enter vehicle model: ");
                String model = sc.nextLine();
                System.out.print("Enter service type: ");
                String type = sc.nextLine();
                System.out.print("Enter service charge: ");
                double charge = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter service status: ");
                String status = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO vehicle_services (customer_name, vehicle_number, vehicle_model, service_type, service_charge, service_status) VALUES (?, ?, ?, ?, ?, ?)"
                );
                ps.setString(1, customer);
                ps.setString(2, vehicleNo);
                ps.setString(3, model);
                ps.setString(4, type);
                ps.setDouble(5, charge);
                ps.setString(6, status);
                ps.executeUpdate();
                System.out.println("Service request registered successfully.");
            } else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM vehicle_services");
                while (rs.next()) {
                    System.out.println(rs.getInt("service_id") + " | " + rs.getString("customer_name") + " | " +
                        rs.getString("vehicle_number") + " | " + rs.getString("vehicle_model") + " | " +
                        rs.getString("service_type") + " | " + rs.getDouble("service_charge") + " | " +
                        rs.getString("service_status"));
                }
            } else if (ch == 3) {
                System.out.print("Enter vehicle number: ");
                String vehicleNo = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM vehicle_services WHERE vehicle_number = ?");
                ps.setString(1, vehicleNo);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt("service_id") + " | " + rs.getString("customer_name") + " | " +
                        rs.getString("vehicle_number") + " | " + rs.getString("vehicle_model") + " | " +
                        rs.getString("service_type") + " | " + rs.getDouble("service_charge") + " | " +
                        rs.getString("service_status"));
                }
            } else if (ch == 4) {
                System.out.print("Enter service ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter new service status: ");
                String status = sc.nextLine();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE vehicle_services SET service_status = ? WHERE service_id = ?"
                );
                ps.setString(1, status);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Service status updated." : "Service record not found.");
            } else if (ch == 5) {
                System.out.print("Enter service ID: ");
                int id = sc.nextInt();
                System.out.print("Enter new service charge: ");
                double charge = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE vehicle_services SET service_charge = ? WHERE service_id = ?"
                );
                ps.setDouble(1, charge);
                ps.setInt(2, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Service charge updated." : "Service record not found.");
            } else if (ch == 6) {
                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM vehicle_services WHERE LOWER(service_status) = 'completed'"
                );
                int rows = ps.executeUpdate();
                System.out.println(rows + " completed service record(s) deleted.");
            } else if (ch == 7) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        con.close();
        sc.close();
    }
}
