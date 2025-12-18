package hu.cubix.hr.norbi.model;

import jakarta.persistence.*;


import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class HolidayRequest {

    @Id
    @GeneratedValue
   private long id;
    @ManyToOne
    private Employee employee;
    @ManyToOne
    private Employee manager;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime requestedDate;
    private LocalDateTime approvedDate;
    @Enumerated(EnumType.STRING)
    private HolidayStatus status;

    public HolidayRequest() {
    }

    public HolidayRequest(long id, Employee employee, Employee manager, LocalDateTime startDate, LocalDateTime endDate, LocalDateTime requestedDate, LocalDateTime approvedDate, HolidayStatus status) {
        this.id = id;
        this.employee = employee;
        this.manager = manager;
        this.startDate = startDate;
        this.endDate = endDate;
        this.requestedDate = requestedDate;
        this.approvedDate = approvedDate;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public Employee getManager() {
        return manager;
    }

    public void setManager(Employee manager) {
        this.manager = manager;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public LocalDateTime getRequestedDate() {
        return requestedDate;
    }

    public void setRequestedDate(LocalDateTime requestedDate) {
        this.requestedDate = requestedDate;
    }

    public LocalDateTime getApprovedDate() {
        return approvedDate;
    }

    public void setApprovedDate(LocalDateTime approvedDate) {
        this.approvedDate = approvedDate;
    }

    public HolidayStatus getStatus() {
        return status;
    }

    public void setStatus(HolidayStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        HolidayRequest that = (HolidayRequest) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }


}
