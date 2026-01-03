package transport.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import transport.model.enums.EmployeeRole;

import java.math.BigDecimal;

@Getter
@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    private String name;

    @Setter
    @Enumerated(EnumType.STRING)
    private EmployeeRole role;

    @Setter
    private BigDecimal salary;

    @ManyToOne
    private Company company;

    public Employee() {}

    public Employee(String name, EmployeeRole role, BigDecimal salary, Company company) {
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.company = company;
    }
}
