package hu.cubix.hr.norbi.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class CompanyForm {

    @Id
    @GeneratedValue()
    Long id;

    String companyForm;

    @OneToMany(mappedBy = "companyForm")
    private List<Company> companies;


    public CompanyForm(Long id, String companyForm, List<Company> companies) {
        this.id = id;
        this.companyForm = companyForm;
        this.companies = companies;
    }

    public CompanyForm() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyForm() {
        return companyForm;
    }

    public void setCompanyForm(String companyForm) {
        this.companyForm = companyForm;
    }

    public List<Company> getCompanies() {
        return companies;
    }

    public void setCompanies(List<Company> companies) {
        this.companies = companies;
    }
}
