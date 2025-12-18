package hu.cubix.hr.norbi.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Position {

    @Id
    @GeneratedValue
    private long id;

    private String name;

    @Enumerated(EnumType.STRING)
    private MinimaQualification minimaQualification;

    @OneToMany(mappedBy = "position")
    List<Employee> employees;


    public Position() {
    }

    public Position(long id, String name, MinimaQualification minimaQualification, List<Employee> employees) {
        this.id = id;
        this.name = name;
        this.minimaQualification = minimaQualification;
        this.employees = employees;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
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

    public MinimaQualification getMinimaQualification() {
        return minimaQualification;
    }

    public void setMinimaQualification(MinimaQualification minimaQualification) {
        this.minimaQualification = minimaQualification;
    }
}
