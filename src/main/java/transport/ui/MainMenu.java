package transport.ui;

import java.util.Scanner;

public class MainMenu {

    private static final Scanner scanner = new Scanner(System.in);

    public static void start() {
        while (true) {
            System.out.println("""
                ===== TRANSPORT COMPANY SYSTEM =====
                1. Companies
                2. Employees
                3. Transport
                4. Reports
                0. Exit
                """);

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> CompanyMenu.show();
                case 2 -> EmployeeMenu.show();
                case 3 -> TransportMenu.show();
                //case 4 -> ReportMenu.show();
                case 0 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
