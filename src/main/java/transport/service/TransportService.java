package transport.service;

import transport.model.entity.Company;
import transport.model.entity.Employee;
import transport.model.entity.Transport;
import transport.repository.CompanyRepository;
import transport.repository.EmployeeRepository;
import transport.repository.TransportRepository;

import java.time.LocalDate;
import java.util.List;

public class TransportService {

    private final TransportRepository transportRepository = new TransportRepository();
    private final EmployeeRepository employeeRepository = new EmployeeRepository();
    private final CompanyRepository companyRepository = new CompanyRepository();

    public void createTransport(
            String start,
            String end,
            LocalDate dep,
            LocalDate arr,
            double price,
            double cargoWeight,
            Long driverId,
            Long companyId
    ) {
        Employee driver = employeeRepository.findById(driverId);
        Company company = companyRepository.findById(companyId);

        transportRepository.save(
                new Transport(start, end, dep, arr, price, cargoWeight, driver, company)
        );
    }

    public List<Transport> getAll() {
        return transportRepository.findAll();
    }

    public List<Transport> getSortedByDestination() {
        return transportRepository.findByDestinationSorted();
    }

    public void markPaid(Long transportId) {
        Transport t = transportRepository.findById(transportId);
        t.markPaid();
        transportRepository.update(t);
    }

    public void deleteTransport(Long id) {
        Transport t = transportRepository.findById(id);
        if (t == null) {
            throw new IllegalArgumentException("Transport not found");
        }
        transportRepository.delete(t);
    }

    public List<Transport> filterByDestination(String destination) {
        return transportRepository.findByDestination(destination);
    }

}
