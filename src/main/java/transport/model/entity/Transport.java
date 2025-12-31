package transport.model.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "transports")
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String startPoint;
    private String endPoint;

    private LocalDate departureDate;
    private LocalDate arrivalDate;

    private double price;

    private boolean paid;

    private double cargoWeight; // 0 ако е превоз на хора

    @ManyToOne
    private Employee driver;

    @ManyToOne
    private Company company;

    public Transport() {}

    public Transport(
            String startPoint,
            String endPoint,
            LocalDate departureDate,
            LocalDate arrivalDate,
            double price,
            double cargoWeight,
            Employee driver,
            Company company
    ) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.price = price;
        this.cargoWeight = cargoWeight;
        this.driver = driver;
        this.company = company;
        this.paid = false;
    }

    public Long getId() { return id; }
    public String getStartPoint() { return startPoint; }
    public String getEndPoint() { return endPoint; }
    public double getPrice() { return price; }
    public boolean isPaid() { return paid; }
    public Employee getDriver() { return driver; }

    public void markPaid() {
        this.paid = true;
    }
}
