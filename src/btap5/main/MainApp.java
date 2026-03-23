package btap5.main;

import btap5.service.PatientService;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientService service = new PatientService();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Danh sách bệnh nhân");
            System.out.println("2. Thêm bệnh nhân");
            System.out.println("3. Cập nhật bệnh án");
            System.out.println("4. Xuất viện & tính phí");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> service.showAll();
                case 2 -> service.addPatient();
                case 3 -> service.updateDisease();
                case 4 -> service.discharge();
                case 5 -> {
                    System.out.println("Thoát chương trình!");
                    return;
                }
                default -> System.out.println("Chọn sai!");
            }
        }
    }
}
