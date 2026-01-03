package transport.ui;

import transport.model.dto.company.CompanyCreateRequest;
import transport.model.dto.company.CompanyEditRequest;
import transport.model.entity.Company;
import transport.service.CompanyService;
import java.util.List;
import java.util.Scanner;

public class CompanyMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CompanyService service = new CompanyService();

    public static void show() {
        while (true) {
            try {
                System.out.println("""
                        1. New company
                        2. Show all companies
                        3. Edit company
                        4. Delete company
                        5. Sort companies by name
                        6. Sort companies by revenue
                        0. Back
                        """);

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> createCompany();
                    case 2 -> list(service.getAllCompanies());
                    case 3 -> editCompany();
                    case 4 -> deleteCompany();
                    case 5 -> list(service.getCompaniesSortedByName());
                    case 6 -> list(service.getCompaniesSortedByRevenue());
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

    private static void createCompany() {
        try {
            CompanyCreateRequest request = new CompanyCreateRequest();

            System.out.print("Company name: ");
            request.setName(scanner.nextLine());

            service.createCompany(request);
            System.out.println("Company created successfully");

        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }


    private static void editCompany() {
        try {
            CompanyEditRequest request = new CompanyEditRequest();

            System.out.print("Company ID: ");
            request.setId(scanner.nextLong());
            scanner.nextLine();

            System.out.print("New name: ");
            request.setName(scanner.nextLine());

            Company company = service.getCompanyById(request.getId());
            String oldCompanyName = company.getName();

            service.updateCompany(request);
            System.out.println("Company name '" + oldCompanyName + "' has been changed to '" + request.getName() + "'!");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }

    private static void deleteCompany() {
        System.out.print("Company ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        Company company = service.getCompanyById(id);
        String deletedCompanyName = company.getName();

        service.deleteCompany(id);
        System.out.println("Company '" + deletedCompanyName + "' deleted");
    }

    private static void list(List<Company> companies) {
        companies.forEach(c ->
                System.out.println(c.getId() + " | " + c.getName() + " | revenue=" + c.getRevenue())
        );
    }
}
