
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class PatientDAO {
    public void addPatient(Patient p) {
        String sql = "INSERT INTO patients(patientName, age, disease, doctorName, consultationFee) VALUES(?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getDisease());
            ps.setString(4, p.getDoctorName());
            ps.setDouble(5, p.getConsultationFee());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Patient Registered Successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void displayPatients() {
        String sql = "SELECT * FROM patients";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println("-------------------------");
                System.out.println("Patient ID: " + rs.getInt("patientId"));
                System.out.println("Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor: " + rs.getString("doctorName"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void searchPatient(int patientId) {
        String sql = "SELECT * FROM patients WHERE patientId=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Patient ID: " + rs.getInt("patientId"));
                    System.out.println("Name: " + rs.getString("patientName"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Disease: " + rs.getString("disease"));
                    System.out.println("Doctor: " + rs.getString("doctorName"));
                    System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));
                } else {
                    System.out.println("Patient Not Found!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateDoctor(int patientId, String doctorName) {
        String sql = "UPDATE patients SET doctorName=? WHERE patientId=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, doctorName);
            ps.setInt(2, patientId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Doctor Assignment Updated Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deletePatient(int patientId) {
        String sql = "DELETE FROM patients WHERE patientId=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Patient Deleted Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
