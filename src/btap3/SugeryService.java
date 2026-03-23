package btap3;

/*
* Phần 1: Phân tích
    JDBC bắt buộc gọi registerOutParameter() để:
    Xác định tham số OUT
    Xác định kiểu dữ liệu
    Nếu không gọi thi JDBC không thể nhận dữ liệu trả về
    Với kiểu DECIMAL trong SQL dùng Types.DECIMAL
*/

import java.math.BigDecimal;
import java.sql.*;


public class SugeryService {
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASS = "123456";
    public void getSurgeryFee(int surgeryId) {
        String sql = "{call GET_SURGERY_FEE(?, ?)}";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, surgeryId);

            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            BigDecimal totalCost = cs.getBigDecimal(2);

            System.out.println("Chi phí phẫu thuật: " + totalCost + " VND");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
