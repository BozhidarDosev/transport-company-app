package transport.ui;

import transport.entity.Company;
import transport.service.CompanyService;

import java.util.Scanner;

public class CompanyMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CompanyService service = new CompanyService();

    public static void show() {
        System.out.println("""
            1. Добави компания
            2. Покажи всички компании
            0. Назад
            """);

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Име: ");
                String name = scanner.nextLine();
                service.createCompany(name);
                System.out.println("Компанията е добавена");
            }
            case 2 -> {
                for (Company c : service.getAllCompanies()) {
                    System.out.println(c.getId() + " - " + c.getName());
                }
            }
        }
    }
}
