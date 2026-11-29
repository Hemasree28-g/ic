import java.sql.*;
class PatientDAO {
    void addPatient(Patient p) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            ps.executeUpdate();

            System.out.println("Patient Registered Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    void displayPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM patients";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("Patient ID: " + rs.getInt("patientId"));
                System.out.println("Patient Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor Name: " + rs.getString("doctorName"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));

                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    void searchPatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Patient Found");

                System.out.println("Patient ID: " + rs.getInt("patientId"));
                System.out.println("Patient Name: " + rs.getString("patientName"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Disease: " + rs.getString("disease"));
                System.out.println("Doctor Name: " + rs.getString("doctorName"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultationFee"));

            } else {

                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 4. Update Doctor Assignment
    void updateDoctor(int patientId, String doctorName) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, doctorName);
            ps.setInt(2, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Doctor Assignment Updated Successfully");

            } else {

                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
    void deletePatient(int patientId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Patient Deleted Successfully");

            } else {

                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}