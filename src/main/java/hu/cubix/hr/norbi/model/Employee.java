package hu.cubix.hr.norbi.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;


@Entity
public class Employee {
    @Id
    @GeneratedValue
    private long id;
    private String userName;
    private String password;
    private String name;
    @ManyToOne()
    private Position position;
    private int salary;
    @ManyToOne
    private Company company;
    private LocalDateTime employmentStartDate;
    @OneToMany(mappedBy = "employee")
    private List<HolidayRequest> holidayRequests;
    @ManyToOne
    private Employee manager;
    @OneToMany(mappedBy = "manager")
    private List<Employee> managedEmployees;


    public Employee() {
    }

    public Employee(long id, String name, Position position, Company company, int salary, LocalDateTime employmentStartDate) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.company = company;
        this.salary = salary;
        this.employmentStartDate = employmentStartDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public LocalDateTime getEmploymentStartDate() {
        return employmentStartDate;
    }

    public void setEmploymentStartDate(LocalDateTime employmentStartDate) {
        this.employmentStartDate = employmentStartDate;
    }

    public List<HolidayRequest> getHolidayRequests() {
        return holidayRequests;
    }

    public void setHolidayRequests(List<HolidayRequest> holidayRequests) {
        this.holidayRequests = holidayRequests;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public List<Employee> getManagedEmployees() {
        return managedEmployees;
    }

    public void setManagedEmployees(List<Employee> managedEmployees) {
        this.managedEmployees = managedEmployees;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
