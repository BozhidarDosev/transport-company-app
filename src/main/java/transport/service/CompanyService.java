package transport.service;

import transport.model.dto.company.CompanyCreateRequest;
import transport.model.dto.company.CompanyEditRequest;
import transport.model.entity.Company;
import transport.repository.CompanyRepository;
import transport.repository.EmployeeRepository;
import transport.validation.ValidationHelper;

import java.util.List;

public class CompanyService {

    private final CompanyRepository repository = new CompanyRepository();
    private final EmployeeRepository employeeRepository = new EmployeeRepository();

    public void createCompany(CompanyCreateRequest request) {
        ValidationHelper.validate(request);

        Company company = new Company(request.getName());

        repository.save(company);
    }

    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    public void updateCompany(CompanyEditRequest request) {
        ValidationHelper.validate(request);

        Company company = repository.findById(request.getId());
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }

        company.setName(request.getName());
        repository.update(company);
    }

    public void deleteCompany(Long id) {
        Company company = repository.findById(id);
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }

        if (!employeeRepository.findByCompanyId(id).isEmpty()) {
            throw new IllegalStateException("Cannot delete company with employees");
        }

        repository.delete(company);
    }

    public List<Company> getCompaniesSortedByName() {
        return repository.findAllSortedByName();
    }

    public List<Company> getCompaniesSortedByRevenue() {
        return repository.findAllSortedByRevenue();
    }

    public Company getCompanyById(Long id) {
        Company company = repository.findById(id);
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }
        return company;
    }

}
