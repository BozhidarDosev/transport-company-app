package transport.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private double revenue;

    public Company() {}

    public Company(String name) {
        this.name = name;
        this.revenue = 0;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public double getRevenue() { return revenue; }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }
    public void setName(String name) {
        this.name = name;
    }

}
