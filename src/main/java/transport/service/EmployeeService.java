package transport.service;

import transport.model.dto.employee.EmployeeCreateRequest;
import transport.model.dto.employee.EmployeeEditRequest;
import transport.model.entity.Company;
import transport.model.entity.Employee;
import transport.repository.CompanyRepository;
import transport.repository.EmployeeRepository;
import transport.validation.ValidationHelper;

import java.util.List;

public class EmployeeService {

    private final EmployeeRepository employeeRepository = new EmployeeRepository();
    private final CompanyRepository companyRepository = new CompanyRepository();

    public void createEmployee(EmployeeCreateRequest request) {
        ValidationHelper.validate(request);

        Company company = companyRepository.findById(request.getCompanyId());
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }

        Employee employee = new Employee(
                request.getName(),
                request.getRole(),
                request.getSalary(),
                company
        );

        employeeRepository.save(employee);
    }


    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByCompanySortedSalary(Long companyId) {
        return employeeRepository.findByCompanySortedBySalary(companyId);
    }

    public List<Employee> getEmployeesByCompanySortedRole(Long companyId) {
        return employeeRepository.findByCompanySortedByRole(companyId);
    }

    public void deleteEmployee(Long employeeId, Long companyId) {
        Employee e = employeeRepository.findById(employeeId);

        if (e == null) {
            throw new IllegalArgumentException("Employee not found");
        }

        if (!e.getCompany().getId().equals(companyId)) {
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

    public void updateEmployeeName(EmployeeEditRequest request) {
        ValidationHelper.validate(request);

        Employee e = employeeRepository.findById(request.getEmployeeId());

        if (e == null || !e.getCompany().getId().equals(request.getCompanyId())) {
            throw new IllegalArgumentException("Employee does not belong to this company");
        }

        e.setName(request.getName());
        employeeRepository.update(e);
    }

}
