package transport.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "transports")
public class Transport {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    private String startPoint;
    @Getter
    private String endPoint;

    @Getter
    @Setter
    private LocalDate departureDate;

    @Getter
    @Setter
    private LocalDate arrivalDate;

    @Getter
    private double price;

    @Getter
    private boolean paid;

    private double cargoWeight; // 0 ако е превоз на хора

    @Getter
    @ManyToOne
    private Employee driver;

    @Getter
    @ManyToOne
    private Company company;

    @Getter
    @Setter
    private Long vehicleId;

    public Transport() {}

    public Transport(
            String startPoint,
            String endPoint,
            LocalDate departureDate,
            LocalDate arrivalDate,
            double price,
            double cargoWeight,
            Employee driver,
            Company company,
            Long vehicleId
    ) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.price = price;
        this.cargoWeight = cargoWeight;
        this.driver = driver;
        this.company = company;
        this.vehicleId = vehicleId;
        this.paid = false;
    }

    public void markPaid() {
        this.paid = true;
    }
}
