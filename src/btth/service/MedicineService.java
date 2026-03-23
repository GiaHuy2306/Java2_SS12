package btth.service;

import btap4.db.DBConnection;

import java.sql.*;
import java.time.LocalDate;

public class MedicineService {
    public void updateMedicineStock(int id, int addedQuantity) {
        String sql = "UPDATE medicines SET stock = stock + ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, addedQuantity);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Cập nhật kho thành công!");
            } else {
                System.out.println("Không tìm thấy thuốc!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void findMedicinesByPriceRange(double minPrice, double maxPrice) {
        String sql = "SELECT * FROM medicines WHERE price BETWEEN ? AND ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);

            ResultSet rs = ps.executeQuery();

            System.out.println("=== DANH SÁCH THUỐC ===");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getInt("stock")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void calculatePrescriptionTotal(int prescriptionId) {
        String sql = "{call CalculatePrescriptionTotal(?, ?)}";

        try (Connection conn = DBConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setInt(1, prescriptionId);
            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            double total = cs.getDouble(2);

            System.out.println("💰 Tổng tiền đơn thuốc: " + total + " VND");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getDailyRevenue(String dateInput) {
        String sql = "{call GetDailyRevenue(?, ?)}";

        try (Connection conn = DBConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            cs.setDate(1, Date.valueOf(LocalDate.parse(dateInput)));
            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            double revenue = cs.getDouble(2);

            System.out.println("Doanh thu ngày: " + revenue + " VND");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
