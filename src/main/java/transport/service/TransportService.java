package transport.service;

import transport.model.dto.transport.TransportCreateRequest;
import transport.model.entity.Company;
import transport.model.entity.Employee;
import transport.model.entity.Transport;
import transport.repository.CompanyRepository;
import transport.repository.EmployeeRepository;
import transport.repository.TransportRepository;
import transport.validation.ValidationHelper;
import java.util.List;

public class TransportService {

    private final TransportRepository transportRepository = new TransportRepository();
    private final EmployeeRepository employeeRepository = new EmployeeRepository();
    private final CompanyRepository companyRepository = new CompanyRepository();

    public void createTransport(TransportCreateRequest request) {
        ValidationHelper.validate(request);

        Company company = companyRepository.findById(request.getCompanyId());
        if (company == null) {
              throw new IllegalArgumentException("Company not found");
        }

        Employee driver = employeeRepository.findById(request.getDriverId());
        if (driver == null) {
            throw new IllegalArgumentException("Driver not found");
        }

        if (request.getArrival().isBefore(request.getDeparture())) {
            throw new IllegalArgumentException("Arrival date cannot be before departure date");
        }

        Transport transport = new Transport(
                request.getFromLocation(),
                request.getToLocation(),
                request.getDeparture(),
                request.getArrival(),
                request.getPrice(),
                request.getCargoWeight() != null ? request.getCargoWeight() : 0.0,
                driver,
                company,
                request.getVehicleId()
        );

        transportRepository.save(transport);
    }


    public List<Transport> getAll() {
        return transportRepository.findAll();
    }

    public List<Transport> getSortedByDestination() {
        return transportRepository.findByDestinationSorted();
    }

    public void markPaid(Long transportId) {
        Transport t = transportRepository.findById(transportId);
        if (t == null) {
            throw new IllegalArgumentException("Transport not found");
        }
        t.markPaid();

        Company company = t.getCompany();
        company.setRevenue(company.getRevenue() + t.getPrice());

        // 3. Persist
        transportRepository.update(t);
        companyRepository.update(company);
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
