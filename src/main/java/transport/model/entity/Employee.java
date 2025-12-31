package transport.model.entity;

import jakarta.persistence.*;
import transport.model.enums.EmployeeRole;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private EmployeeRole role;

    private double salary;

    @ManyToOne
    private Company company;

    public Employee() {}

    public Employee(String name, EmployeeRole role, double salary, Company company) {
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.company = company;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public EmployeeRole getRole() { return role; }
    public double getSalary() { return salary; }
    public Company getCompany() { return company; }

    public void setName(String name) { this.name = name; }
    public void setRole(EmployeeRole role) { this.role = role; }
    public void setSalary(double salary) { this.salary = salary; }
}
