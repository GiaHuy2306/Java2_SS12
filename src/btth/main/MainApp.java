package btth.main;

import btth.service.MedicineService;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MedicineService service = new MedicineService();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Cập nhật kho thuốc");
            System.out.println("2. Tìm thuốc theo giá");
            System.out.println("3. Tính tiền đơn thuốc");
            System.out.println("4. Doanh thu theo ngày");
            System.out.println("5. Thoát");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("ID thuốc: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Số lượng thêm: ");
                    int qty = Integer.parseInt(sc.nextLine());
                    service.updateMedicineStock(id, qty);
                }
                case 2 -> {
                    System.out.print("Giá min: ");
                    double min = Double.parseDouble(sc.nextLine());
                    System.out.print("Giá max: ");
                    double max = Double.parseDouble(sc.nextLine());
                    service.findMedicinesByPriceRange(min, max);
                }
                case 3 -> {
                    System.out.print("ID đơn thuốc: ");
                    int id = Integer.parseInt(sc.nextLine());
                    service.calculatePrescriptionTotal(id);
                }
                case 4 -> {
                    System.out.print("Ngày (yyyy-MM-dd): ");
                    String date = sc.nextLine();
                    service.getDailyRevenue(date);
                }
                case 5 -> {
                    System.exit(0);
                }
            }
        }
    }
}
