package transport.service;

import transport.model.entity.Company;
import transport.model.entity.Employee;
import transport.model.enums.EmployeeRole;
import transport.repository.CompanyRepository;
import transport.repository.EmployeeRepository;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepository employeeRepository = new EmployeeRepository();
    private final CompanyRepository companyRepository = new CompanyRepository();

    public void createEmployee(
            String name,
            EmployeeRole role,
            double salary,
            Long companyId
    ) {
        Company company = companyRepository.findById(companyId);
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }

        employeeRepository.save(
                new Employee(name, role, salary, company)
        );
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesSortedByRoleAndSalary() {
        return employeeRepository.findSortedByRoleAndSalary();
    }


    public void deleteEmployee(Long employeeId, Long companyId) {
        Employee e = employeeRepository.findById(employeeId);

        if (e == null || !e.getCompany().getId().equals(companyId)) {
            throw new IllegalArgumentException("Employee does not belong to this company");
        }

        employeeRepository.delete(e);
    }


    public Employee getEmployeeById(Long employeeId, Long companyId) {
        Employee e = employeeRepository.findById(employeeId);

        if (e == null || !e.getCompany().getId().equals(companyId)) {
            throw new IllegalArgumentException("Employee does not belong to this company");
        }

        return e;
    }

}
