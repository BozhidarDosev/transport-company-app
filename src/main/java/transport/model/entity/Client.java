package transport.model.entity;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "clients")
public class Client {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    private String name;

    private boolean hasPaid;

    @Getter
    @ManyToOne
    private Company company;

    public Client() {}

    public Client(String name, Company company) {
        this.name = name;
        this.company = company;
        this.hasPaid = false;
    }

    public boolean hasPaid() { return hasPaid; }

    public void markPaid() {
        this.hasPaid = true;
    }
}
