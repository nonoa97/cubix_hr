package hu.cubix.hr.norbi.service;
import hu.cubix.hr.norbi.model.Company;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.repository.CompanyRepository;
import hu.cubix.hr.norbi.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CompanyService {


    @Autowired
   private CompanyRepository companyRepository;
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private EmployeeRepository employeeRepository;


    public List<Company> getCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompany(Long id) {
        return companyRepository.findById(id).orElse(null);
    }

    public List<Company> getCompaniesWithEmployees() {
        return companyRepository.findAllWithEmployees();
    }

    public Company getCompanyWithEmployees(Long id) {
        return companyRepository.findCompanyWithEmployeesById(id).orElse(null);
    }

    public Company createCompany(Company  company){

        return companyRepository.save(company);
    }


    @Transactional
    public void deleteCompany(Long id) {
       companyRepository.deleteById(id);
    }

    @Transactional
    public Company updateCompany(Company company) {
        if(getCompany(company.getId()) == null) {
            return null;
        }

    return companyRepository.save(company);
    }


    @Transactional
    public Company addNewEmployee(Long companyId, Employee employee) {
        Company company = getCompanyWithEmployees(companyId);
        if(company == null) {
            return null;
        }
        company.addEmployee(employee);
        employeeService.createEmployee(employee);


        return company;
    }

    @Transactional
    public Company removeEmployee(Long companyId, Long employeeId) {
        Company company = companyRepository.findCompanyWithEmployeesById(companyId).orElse(null);
        Employee employee = employeeService.getEmployee(employeeId);
        company.getEmployees().remove(employee);
        employee.setCompany(null);

        return company;

    }

    @Transactional
    public Company updateEmployees(long id, List<Employee> newEmployees) {
        Company company = companyRepository.findCompanyWithEmployeesById(id).get();


        for (Employee employee : company.getEmployees()) {
            employee.setCompany(null);
            employeeService.save(employee);
        }

        company.getEmployees().clear();


        for (Employee employee : newEmployees) {
            employee.setCompany(company);
            employeeService.save(employee);
            company.getEmployees().add(employee);
        }

        return company;
    }


    public List<Company> findAllCompany(boolean full) {
        if(full) {
            return getCompaniesWithEmployees();
        }
        return getCompanies();
    }

    public Company findCompany(Long id, boolean full) {
        if (full){
            return getCompanyWithEmployees(id);
        }
        return getCompany(id);
    }

}
