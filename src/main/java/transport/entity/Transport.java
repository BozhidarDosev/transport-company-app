package transport.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transports")
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String startPoint;
    private String endPoint;
    private double price;
    private boolean paid;

    @ManyToOne
    private Employee driver;
}
