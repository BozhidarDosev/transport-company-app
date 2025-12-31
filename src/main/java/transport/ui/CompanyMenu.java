package transport.ui;

import transport.model.entity.Company;
import transport.repository.CompanyRepository;
import transport.service.CompanyService;

import java.util.List;
import java.util.Scanner;

public class CompanyMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CompanyService service = new CompanyService();

    public static void show() {
        while (true) {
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
                case 0 -> { return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void createCompany() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        service.createCompany(name);
        System.out.println("Company '" + name + "'created");
    }

    private static void editCompany() {
        System.out.print("Company ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        Company company = service.getCompanyById(id);
        String oldCompanyName = company.getName();

        System.out.print("New name: ");
        String newName = scanner.nextLine();

        service.updateCompany(id, newName);
        System.out.println("Company name '" + oldCompanyName + "' has been changed to '" + newName +"'!" );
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
