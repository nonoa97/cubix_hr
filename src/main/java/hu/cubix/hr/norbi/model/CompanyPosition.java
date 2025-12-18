package hu.cubix.hr.norbi.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class CompanyPosition {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Position position;

    @ManyToOne
    private Company company;

    private int minSalary;



    public CompanyPosition() {
    }

    public CompanyPosition(Long id, Position position, Company company, int minSalary) {
        this.id = id;
        this.position = position;
        this.company = company;
        this.minSalary = minSalary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public int getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(int minSalary) {
        this.minSalary = minSalary;
    }

}
