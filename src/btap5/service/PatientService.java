package btap5.service;

import btap5.db.DBConnection2;

import java.sql.*;
import java.util.Scanner;

public class PatientService {

    Scanner sc = new Scanner(System.in);

    public void showAll() {
        String sql = "SELECT * FROM patient";

        try (Connection conn = DBConnection2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("=== DANH SÁCH BỆNH NHÂN ===");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("department")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addPatient() {
        String sql = "INSERT INTO patient(name, age, department, disease, admission_date) VALUES (?, ?, ?, ?, CURDATE())";

        try (Connection conn = DBConnection2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("Tên: ");
            String name = sc.nextLine();

            System.out.print("Tuổi: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Khoa: ");
            String dept = sc.nextLine();

            System.out.print("Bệnh: ");
            String disease = sc.nextLine();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, dept);
            ps.setString(4, disease);

            ps.executeUpdate();

            System.out.println("Thêm thành công!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateDisease() {
        String sql = "UPDATE patient SET disease = ? WHERE id = ?";

        try (Connection conn = DBConnection2.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("Nhập ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Bệnh mới: ");
            String disease = sc.nextLine();

            ps.setString(1, disease);
            ps.setInt(2, id);

            int row = ps.executeUpdate();

            if (row > 0) {
                System.out.println("Cập nhật thành công!");
            }else {
                System.out.println("Không tìm thấy bệnh nhân");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void discharge() {
        String sql = "{call CALCULATE_DISCHARGE_FEE(?, ?)}";

        try (Connection conn = DBConnection2.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {

            System.out.print("Nhập ID bệnh nhân: ");
            int id = Integer.parseInt(sc.nextLine());

            cs.setInt(1, id);
            cs.registerOutParameter(2, Types.DECIMAL);

            cs.execute();

            double fee = cs.getDouble(2);

            System.out.println("Viện phí: " + fee + " VND");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
