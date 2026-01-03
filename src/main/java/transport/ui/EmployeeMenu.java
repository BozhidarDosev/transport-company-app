package transport.ui;

import transport.model.dto.employee.EmployeeCreateRequest;
import transport.model.dto.employee.EmployeeEditRequest;
import transport.model.entity.Employee;
import transport.model.enums.EmployeeRole;
import transport.service.EmployeeService;
import java.util.Scanner;

public class EmployeeMenu {

    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void show() {
        while (true) {
            try {
                System.out.println("""
                        1. New employee
                        2. Show all employees
                        3. Sort by salary
                        4. Sort by role
                        5. Delete employee
                        6. Edit employee
                        0. Back
                        """);

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> createEmployee();
                    case 2 -> service.getAllEmployees().forEach(EmployeeMenu::print);
                    case 3 -> sortByCompanySalary();
                    case 4 -> sortByCompanyRole();
                    case 5 -> deleteEmployee();
                    case 6 -> editEmployee();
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

    private static void createEmployee() {
        try {
            EmployeeCreateRequest request = new EmployeeCreateRequest();

            System.out.print("Name: ");
            request.setName(scanner.nextLine());

            System.out.print("Role (DRIVER, DISPATCHER, MANAGER, MECHANIC): ");
            request.setRole(EmployeeRole.valueOf(scanner.nextLine().toUpperCase()));

            System.out.print("Salary: ");
            request.setSalary(scanner.nextBigDecimal());

            System.out.print("Company ID: ");
            request.setCompanyId(scanner.nextLong());

            service.createEmployee(request);
            System.out.println("Employee created");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }
    private static void print(Employee e) {
        System.out.println(
                e.getId() + " | " +
                        e.getName() + " | " +
                        e.getRole() + " | " +
                        e.getSalary()
        );
    }

    private static void sortByCompanySalary() {
        System.out.print("Company ID: ");
        Long companyId = scanner.nextLong();
        scanner.nextLine();

        service.getEmployeesByCompanySortedSalary(companyId)
                .forEach(EmployeeMenu::print);
        System.out.println();
    }

    private static void sortByCompanyRole() {
        System.out.print("Company ID: ");
        Long companyId = scanner.nextLong();
        scanner.nextLine();

        service.getEmployeesByCompanySortedRole(companyId)
                .forEach(EmployeeMenu::print);
        System.out.println();
    }

    private static void deleteEmployee() {
        try{
        System.out.print("Employee ID: ");
        Long empId = scanner.nextLong();
        System.out.print("Company ID: ");
        Long compId = scanner.nextLong();
        scanner.nextLine();

        String deletedEmployeeName = service.getEmployeeById(empId,compId).getName();

        service.deleteEmployee(empId, compId);
        System.out.println("Employee '" + deletedEmployeeName + "' has been deleted successfully");
        }catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private static void editEmployee() {
        try {
            EmployeeEditRequest request = new EmployeeEditRequest();

            System.out.print("Employee ID: ");
            request.setEmployeeId(scanner.nextLong());
            System.out.print("Company ID: ");
            request.setCompanyId(scanner.nextLong());
            scanner.nextLine();

            System.out.print("New name: ");
            request.setName(scanner.nextLine());

            String oldName = service.getEmployeeById(request.getEmployeeId(), request.getCompanyId()).getName();
            service.updateEmployeeName(request);

            System.out.println("Employee '" + oldName + "' changed to '" + request.getName() + "'");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }


}
