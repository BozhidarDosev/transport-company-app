package transport.ui;

import transport.model.dto.client.ClientCreateRequest;
import transport.model.entity.Client;
import transport.service.ClientService;

import java.util.Scanner;

public class ClientMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ClientService service = new ClientService();

    public static void show() {
        while (true) {
            try {
                System.out.println("""
                        1. New client
                        2. Show all clients
                        3. Mark client as paid
                        4. Delete client
                        0. Back
                        """);

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> createClient();
                    case 2 -> service.getAllClients().forEach(ClientMenu::print);
                    case 3 -> markPaid();
                    case 4 -> deleteClient();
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

    private static void createClient() {
        try {
            ClientCreateRequest req = new ClientCreateRequest();

            System.out.print("Client name: ");
            req.setName(scanner.nextLine());

            System.out.print("Company ID: ");
            req.setCompanyId(scanner.nextLong());
            scanner.nextLine();

            service.createClient(req);
            System.out.println("Client created successfully");

        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
            scanner.nextLine();
        }
    }


    private static void markPaid() {
        System.out.print("Client ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        service.markClientPaid(id);
        System.out.println("Client marked as paid");
    }

    private static void deleteClient() {
        System.out.print("Client ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        service.deleteClient(id);
        System.out.println("Client deleted");
    }

    private static void print(Client c) {
        System.out.println(
                c.getId() + " | " +
                        c.getName() +
                        " | paid=" + (c.hasPaid() ? "YES" : "NO") +
                        " | company=" + c.getCompany().getName()
        );
    }
}
