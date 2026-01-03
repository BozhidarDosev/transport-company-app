package transport.ui;

import transport.model.dto.vehicle.VehicleCreateRequest;
import transport.model.entity.Vehicle;
import transport.model.enums.VehicleType;
import transport.service.VehicleService;
import java.util.Scanner;

public class VehicleMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final VehicleService service = new VehicleService();

    public static void show() {
        while (true) {
            try {
                System.out.println("""
                        1. New vehicle
                        2. Show all vehicles
                        3. Edit vehicle
                        4. Delete vehicle
                        0. Back
                        """);

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> create();
                    case 2 -> service.getAllVehicles().forEach(VehicleMenu::print);
                    case 3 -> edit();
                    case 4 -> delete();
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
            VehicleCreateRequest request = new VehicleCreateRequest();

            System.out.print("Type (BUS, TRUCK, TANKER): ");
            request.setType(VehicleType.valueOf(scanner.nextLine().toUpperCase()));

            System.out.print("Registration number: ");
            request.setRegistrationNumber(scanner.nextLine());

            System.out.print("Capacity: ");
            request.setCapacity(scanner.nextInt());

            System.out.print("Company ID: ");
            request.setCompanyId(scanner.nextLong());

            service.createVehicle(request);
            System.out.println("Vehicle created");

        }catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }


    private static void edit() {
        System.out.print("Vehicle ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        System.out.print("New type: ");
        VehicleType type = VehicleType.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("New capacity: ");
        double capacity = scanner.nextDouble();
        scanner.nextLine();

        service.updateVehicle(id, type, capacity);
        System.out.println("Vehicle updated");
    }

    private static void delete() {
        System.out.print("Vehicle ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        service.deleteVehicle(id);
        System.out.println("Vehicle deleted");
    }

    private static void print(Vehicle v) {
        System.out.println(
                v.getId() + " | " +
                        v.getType() + " | " +
                        v.getRegistrationNumber() +
                        " | capacity=" + v.getCapacity() +
                        " | company=" + v.getCompany().getName()
        );
    }
}
