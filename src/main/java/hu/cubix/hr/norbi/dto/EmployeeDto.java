package hu.cubix.hr.norbi.dto;

import java.time.LocalDateTime;

public class EmployeeDto {

    private long id;
    private String name;
    private String job;
    private int salary;
    private LocalDateTime employmentStartDate;

    public EmployeeDto() {
    }

    public EmployeeDto(long id, String name, String job, int salary, LocalDateTime employmentStartDate) {
        this.id = id;
        this.name = name;
        this.job = job;
        this.salary = salary;
        this.employmentStartDate = employmentStartDate;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public LocalDateTime getEmploymentStartDate() {
        return employmentStartDate;
    }

    public void setEmploymentStartDate(LocalDateTime employmentStartDate) {
        this.employmentStartDate = employmentStartDate;
    }
}
