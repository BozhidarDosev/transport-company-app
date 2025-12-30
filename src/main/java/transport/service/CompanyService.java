package transport.service;

import transport.entity.Company;
import transport.repository.CompanyRepository;

import java.util.List;

public class CompanyService {

    private final CompanyRepository repository = new CompanyRepository();

    public void createCompany(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Името е задължително");
        }
        repository.save(new Company(name));
    }

    public List<Company> getAllCompanies() {
        return repository.findAll();
    }
}
