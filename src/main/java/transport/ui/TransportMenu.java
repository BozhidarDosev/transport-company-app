package transport.ui;

import transport.model.entity.Transport;
import transport.service.TransportService;

import java.time.LocalDate;
import java.util.Scanner;

public class TransportMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TransportService service = new TransportService();

    public static void show() {
        while (true) {
            System.out.println("""
                1. New transport
                2. Show all transports
                3. Sort by destination
                4. Filter by destination
                5. Mark transport as paid
                6. Delete transport
                0. Back
                """);

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> create();
                case 2 -> service.getAll().forEach(TransportMenu::print);
                case 3 -> service.getSortedByDestination().forEach(TransportMenu::print);
                case 4 -> filterByDestination();
                case 5 -> markPaid();
                case 6 -> deleteTransport();

                case 0 -> { return; }
            }
        }
    }

    private static void create() {
        System.out.print("From: ");
        String from = scanner.nextLine();

        System.out.print("To: ");
        String to = scanner.nextLine();

        System.out.print("Departure (YYYY-MM-DD): ");
        LocalDate dep = LocalDate.parse(scanner.nextLine());

        System.out.print("Arrival (YYYY-MM-DD): ");
        LocalDate arr = LocalDate.parse(scanner.nextLine());

        System.out.print("Price: ");
        double price = scanner.nextDouble();

        System.out.print("Cargo weight (0 if people): ");
        double weight = scanner.nextDouble();

        System.out.print("Driver ID: ");
        Long driverId = scanner.nextLong();

        System.out.print("Company ID: ");
        Long companyId = scanner.nextLong();

        scanner.nextLine();

        service.createTransport(from, to, dep, arr, price, weight, driverId, companyId);
        System.out.println("Transport created");
    }

    private static void markPaid() {
        System.out.print("Transport ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        service.markPaid(id);
        System.out.println("Transport marked as paid");
    }

    private static void print(Transport t) {
        System.out.println(
                t.getId() + " | " +
                        t.getStartPoint() + " -> " +
                        t.getEndPoint() +
                        " | price=" + t.getPrice() +
                        " | paid=" + (t.isPaid() ? "YES" : "NO")
        );
    }


    private static void filterByDestination() {
        System.out.print("Destination: ");
        String dest = scanner.nextLine();

        service.filterByDestination(dest)
                .forEach(TransportMenu::print);
    }

    private static void deleteTransport() {
        System.out.print("Transport ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        service.deleteTransport(id);
        System.out.println("Transport deleted");
    }

}
