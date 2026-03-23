package btap2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/*
* Phần 1: Phân tích
* setDouble hay setInt truyền vào đúng kiểu dữ liệu nguyên thủy
* còn Statement nó se chuyển thành String
* */

//Phần 2: Viết lại code
public class UpdateVital {
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASS = "123456";
    public boolean updateVitalSigns(int patientId, double temperature, int heartRate) {
        String sql = "UPDATE patients SET temperature = ?, heart_rate = ? WHERE patient_id = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, temperature);
            ps.setInt(2, heartRate);
            ps.setInt(3, patientId);

            int rowsUpdated = ps.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
