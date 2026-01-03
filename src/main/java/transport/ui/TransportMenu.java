package transport.ui;

import transport.model.dto.transport.TransportCreateRequest;
import transport.model.entity.Transport;
import transport.service.TransportFileService;
import transport.service.TransportService;

import java.time.LocalDate;
import java.util.Scanner;

public class TransportMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TransportService service = new TransportService();
    private static final TransportFileService fileService = new TransportFileService();

    public static void show() {
        while (true) {
            try {
                System.out.println("""
                        1. New transport
                        2. Show all transports
                        3. Sort by destination
                        4. Filter by destination
                        5. Mark transport as paid
                        6. Delete transport
                        7. Export transports to file
                        8. Show transports from file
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
                    case 7 -> fileService.exportToFile();
                    case 8 -> fileService.showFromFile();
                    case 0 -> {
                        return;
                    }
                }
            } catch (RuntimeException e) {
                System.out.println("Error: Wrong input.");
            }
        }
    }

    private static void create() {
        try {
            TransportCreateRequest request = new TransportCreateRequest();

            System.out.print("From: ");
            request.setFromLocation(scanner.nextLine());

            System.out.print("To: ");
            request.setToLocation(scanner.nextLine());

            System.out.print("Departure (YYYY-MM-DD): ");
            request.setDeparture(LocalDate.parse(scanner.nextLine()));

            System.out.print("Arrival (YYYY-MM-DD): ");
            request.setArrival(LocalDate.parse(scanner.nextLine()));

            System.out.print("Price: ");
            request.setPrice(scanner.nextDouble());

            System.out.print("Cargo weight (0 if people): ");
            request.setCargoWeight(scanner.nextDouble());

            System.out.print("Driver ID: ");
            request.setDriverId(scanner.nextLong());

            System.out.print("Company ID: ");
            request.setCompanyId(scanner.nextLong());

            System.out.print("Vehicle ID: ");
            request.setVehicleId(scanner.nextLong());

            service.createTransport(request);
            System.out.println("Transport created");
        }catch (IllegalArgumentException e) {
             System.out.println("Validation error: " + e.getMessage());
        }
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
