package transport.service;

import transport.model.entity.Company;
import transport.repository.CompanyRepository;

import java.util.List;

public class CompanyService {

    private final CompanyRepository repository = new CompanyRepository();

    public void createCompany(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Please input a name.");
        }
        repository.save(new Company(name));
    }

    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    public void updateCompany(Long id, String newName) {
        Company company = repository.findById(id);
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }
        company.setName(newName);
        repository.update(company);
    }

    public void deleteCompany(Long id) {
        Company company = repository.findById(id);
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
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
