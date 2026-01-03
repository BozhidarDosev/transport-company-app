package transport.service;

import transport.model.dto.vehicle.VehicleCreateRequest;
import transport.model.entity.Company;
import transport.model.entity.Vehicle;
import transport.model.enums.VehicleType;
import transport.repository.CompanyRepository;
import transport.repository.VehicleRepository;
import transport.validation.ValidationHelper;

import java.util.List;

public class VehicleService {

    private final VehicleRepository vehicleRepository = new VehicleRepository();
    private final CompanyRepository companyRepository = new CompanyRepository();

    public void createVehicle(VehicleCreateRequest request){
        ValidationHelper.validate(request);

        Company company = companyRepository.findById(request.getCompanyId());
        if (company == null) {
            throw new IllegalArgumentException("Company not found");
        }

        Vehicle vehicle = new Vehicle(
                request.getType(),
                request.getRegistrationNumber(),
                request.getCapacity(),
                company
        );

        vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public void updateVehicle(Long id, VehicleType type, double capacity) {
        Vehicle v = vehicleRepository.findById(id);
        if (v == null) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        v.setType(type);
        v.setCapacity(capacity);
        vehicleRepository.update(v);
    }

    public void deleteVehicle(Long id) {
        Vehicle v = vehicleRepository.findById(id);
        if (v == null) {
            throw new IllegalArgumentException("Vehicle not found");
        }

        vehicleRepository.delete(v);
    }
}
