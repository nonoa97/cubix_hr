package hu.cubix.hr.norbi.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity

public class Company {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

//    @Enumerated(EnumType.STRING)
//    private CompanyFormEnum companyForm;

    @ManyToOne
    private CompanyForm companyForm;

    private int registrationNumber;

    private String address;

    @OneToMany(mappedBy = "company")
    private List<Employee> employees;

    @OneToMany(mappedBy = "company")
    private List<CompanyPosition> positions;

    public Company() {
    }

    public Company(Long id, String name, CompanyForm companyForm, int registrationNumber, String address, List<Employee> employees, List<CompanyPosition> positions) {
        this.id = id;
        this.name = name;
        this.companyForm = companyForm;
        this.registrationNumber = registrationNumber;
        this.address = address;
        this.employees = employees;
        this.positions = positions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CompanyForm getCompanyForm() {
        return companyForm;
    }

    public void setCompanyForm(CompanyForm companyForm) {
        this.companyForm = companyForm;
    }

    public int getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(int registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }

    public List<CompanyPosition> getPositions() {
        return positions;
    }

    public void setPositions(List<CompanyPosition> positions) {
        this.positions = positions;
    }

    public void addEmployee(Employee employee) {
        if(this.employees == null)
            this.employees = new ArrayList<>();

        employees.add(employee);
        employee.setCompany(this);
    }
}
