package btap4.service;

import btap4.db.DBConnection;
import btap4.model.Result;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

// PreparedStatement giúp SQL parse 1 lần, tạo execution 1 lần
public class ResultService {
    public void insertBatch(List<Result> results) {
        String sql = "INSERT INTO lab_results(patient_id, test_name, value) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false);

            for (Result r : results) {
                ps.setInt(1, r.getPatientId());
                ps.setString(2, r.getTestName());
                ps.setDouble(3, r.getValue());

                ps.addBatch();
            }

            ps.executeBatch();

            conn.commit();

            System.out.println("Nạp dữ liệu thành công!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
