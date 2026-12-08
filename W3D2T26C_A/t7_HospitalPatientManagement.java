import java.sql.*;
import java.util.Scanner;

class HospitalPatientManagement {
    static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Doctor Name and Consultation Fee");
            System.out.println("5. Delete Patient Record");
            System.out.println("6. Display Patients by Doctor");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Enter patient name: ");
                String name = sc.nextLine();
                System.out.print("Enter age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter disease: ");
                String disease = sc.nextLine();
                System.out.print("Enter doctor name: ");
                String doctor = sc.nextLine();
                System.out.print("Enter consultation fee: ");
                double fee = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO patients (patient_name, age, disease, doctor_name, consultation_fee) VALUES (?, ?, ?, ?, ?)"
                );
                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, disease);
                ps.setString(4, doctor);
                ps.setDouble(5, fee);
                ps.executeUpdate();
                System.out.println("Patient registered successfully.");
            } else if (ch == 2) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM patients");
                while (rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " | " + rs.getString("patient_name") + " | " +
                        rs.getInt("age") + " | " + rs.getString("disease") + " | " +
                        rs.getString("doctor_name") + " | " + rs.getDouble("consultation_fee"));
                }
            } else if (ch == 3) {
                System.out.print("Enter patient ID: ");
                int id = sc.nextInt();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE patient_id = ?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " | " + rs.getString("patient_name") + " | " +
                        rs.getInt("age") + " | " + rs.getString("disease") + " | " +
                        rs.getString("doctor_name") + " | " + rs.getDouble("consultation_fee"));
                } else {
                    System.out.println("Patient not found.");
                }
            } else if (ch == 4) {
                System.out.print("Enter patient ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter new doctor name: ");
                String doctor = sc.nextLine();
                System.out.print("Enter new consultation fee: ");
                double fee = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                    "UPDATE patients SET doctor_name = ?, consultation_fee = ? WHERE patient_id = ?"
                );
                ps.setString(1, doctor);
                ps.setDouble(2, fee);
                ps.setInt(3, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Patient record updated." : "Patient not found.");
            } else if (ch == 5) {
                System.out.print("Enter patient ID: ");
                int id = sc.nextInt();
                PreparedStatement ps = con.prepareStatement("DELETE FROM patients WHERE patient_id = ?");
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Patient record deleted." : "Patient not found.");
            } else if (ch == 6) {
                System.out.print("Enter doctor name: ");
                String doctor = sc.nextLine();
                PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE doctor_name = ?");
                ps.setString(1, doctor);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println(rs.getInt("patient_id") + " | " + rs.getString("patient_name") + " | " +
                        rs.getInt("age") + " | " + rs.getString("disease") + " | " +
                        rs.getString("doctor_name") + " | " + rs.getDouble("consultation_fee"));
                }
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
