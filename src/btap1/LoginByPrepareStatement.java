package btap1;

import java.sql.*;



/* Phần 1: Phân tích
    PreparedStatement tách biệt SQL và dữ liệu đầu vào
    Thay vì nối chuỗi thì nó dùng dấu ?

    PreparedStatement thay vì ' OR '1'='1 thì nó sẽ hiểu là
    password = "' OR '1'='1" sẽ là một chuỗi chứ ko phải lệnh
*/

// Phần 2: Viết lại code
public class LoginByPrepareStatement {
    private static final String URL = "jdbc:mysql://localhost:3306/hospital";
    private static final String USER = "root";
    private static final String PASS = "123456";
    public boolean login(String doctorCode, String password) {
        String sql = "SELECT * FROM doctors WHERE doctor_code = ? AND password = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctorCode);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
