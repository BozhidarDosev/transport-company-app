package transport.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import transport.model.enums.VehicleType;

@Getter
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Setter
    private VehicleType type;

    @Setter
    private String registrationNumber;

    @Setter
    private double capacity;

    @Setter
    @ManyToOne
    private Company company;

    public Vehicle() {}

    public Vehicle(VehicleType type, String registrationNumber, double capacity, Company company) {
        this.type = type;
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.company = company;
    }
}
