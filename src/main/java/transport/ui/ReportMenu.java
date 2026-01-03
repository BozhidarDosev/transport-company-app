package transport.ui;

import transport.service.ReportService;

import java.time.LocalDate;
import java.util.Scanner;

public class ReportMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ReportService service = new ReportService();

    public static void show() {
        while (true) {
            try {
                System.out.println("""
                        1. Transport summary
                        2. Transports by driver
                        3. Revenue by driver
                        4. Company revenue for period
                        0. Back
                        """);

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> service.printSummary();
                    case 2 -> service.printTransportsByDriver();
                    case 3 -> service.printRevenueByDriver();
                    case 4 -> companyRevenuePeriod();
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: Wrong input.");
            }
        }
    }

    private static void companyRevenuePeriod() {
        System.out.print("Company ID: ");
        Long companyId = scanner.nextLong();
        scanner.nextLine();

        System.out.print("From (YYYY-MM-DD): ");
        LocalDate from = LocalDate.parse(scanner.nextLine());

        System.out.print("To (YYYY-MM-DD): ");
        LocalDate to = LocalDate.parse(scanner.nextLine());

        service.printCompanyRevenuePeriod(companyId, from, to);
    }
}
