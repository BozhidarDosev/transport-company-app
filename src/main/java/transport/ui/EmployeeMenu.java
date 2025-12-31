package transport.ui;

import transport.model.entity.Employee;
import transport.model.enums.EmployeeRole;
import transport.service.EmployeeService;

import java.util.Scanner;

public class EmployeeMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void show() {
        while (true) {
            System.out.println("""
                1. New employee
                2. Show all employees
                3. Sort by role and salary
                4. Delete employee
                0. Back
                """);

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> createEmployee();
                case 2 -> service.getAllEmployees().forEach(EmployeeMenu::print);
                case 3 -> {
                    service.getEmployeesSortedByRoleAndSalary().forEach(EmployeeMenu::print);
                    System.out.println();
                }
                case 4 -> deleteEmployee();
                case 0 -> { return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void createEmployee() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Role (DRIVER, DISPATCHER, MANAGER, MECHANIC): ");
        EmployeeRole role = EmployeeRole.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Salary: ");
        double salary = scanner.nextDouble();

        System.out.print("Company ID: ");
        Long companyId = scanner.nextLong();
        scanner.nextLine();

        service.createEmployee(name, role, salary, companyId);
        System.out.println("Employee created");
    }

    private static void print(Employee e) {
        System.out.println(
                e.getId() + " | " +
                        e.getName() + " | " +
                        e.getRole() + " | " +
                        e.getSalary()
        );
    }

    private static void deleteEmployee() {
        System.out.print("Employee ID: ");
        Long empId = scanner.nextLong();
        System.out.print("Company ID: ");
        Long compId = scanner.nextLong();
        scanner.nextLine();

        String deletedEmployeName = service.getEmployeeById(empId,compId).getName();

        service.deleteEmployee(empId, compId);
        System.out.println("Employee '" + deletedEmployeName + "' has been deleted successfully");
    }

}
