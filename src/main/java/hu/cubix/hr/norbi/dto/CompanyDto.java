package hu.cubix.hr.norbi.dto;

import java.util.List;

public class CompanyDto {

    private Long id;
    private String name;
    private int registrationNumber;
    private String address;
    private List<EmployeeDto> employees;


    public CompanyDto() {
    }

    public CompanyDto(Long id, String name, int registrationNumber, String address, List<EmployeeDto> employees) {
        this.id = id;
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.address = address;
        this.employees = employees;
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

    public List<EmployeeDto> getEmployees() {
        return employees;
    }

    public void setEmployees(List<EmployeeDto> employees) {
        this.employees = employees;
    }
}
