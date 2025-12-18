package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.model.Company;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.model.Position;
import hu.cubix.hr.norbi.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureTestDatabase
public class CompanyServiceIT {

    @Autowired
    CompanyRepository companyRepository;
    @Autowired
    CompanyService companyService;
    @Autowired
    EmployeeRepository employeeRepository;
    @Autowired
    PositionRepository positionRepository;
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    CompanyFormRepository companyFormRepository;
    @Autowired
    CompanyPositionRepository companyPositionRepository;

    private Company createCompany(Company company){
        return companyRepository.save(company);
    }

    private Employee createEmployee(Employee employee, Position position){


        employee.setPosition(position);
        return employeeRepository.save(employee);
    }

    private Position createPosition() {
        Position position = new Position();
        position.setName("Test Position");
       return positionRepository.save(position);

    }

    @BeforeEach
    public void setUp() {

        companyPositionRepository.deleteAll();
        employeeRepository.deleteAll();

        companyRepository.deleteAll();
        positionRepository.deleteAll();
        companyFormRepository.deleteAll();


    }



    @Test
    public void addEmployeeToCompanyTest() {

        Position position = createPosition();
        Company company = new Company();
        Employee employee = new Employee();
        employee.setPosition(position);
        long companyId = createCompany(company).getId();

        companyService.addNewEmployee(companyId, employee);

        Employee savedEmployee = employeeRepository.findById(employee.getId()).get();
        assertThat(companyService.getCompanyWithEmployees(companyId).getEmployees().size()).isEqualTo(1);
        assertThat(savedEmployee.getCompany().getId()).isEqualTo(companyId);

    }


    @Test
    public void removeEmployeeFromCompanyTest() {

        Position position = createPosition();
        Employee employee = new Employee();
        long employeeId = createEmployee(employee, position).getId();

        Company company = new Company();
        company.setEmployees(List.of(employee));
        long companyId = createCompany(company).getId();


        companyService.removeEmployee(companyId, employeeId);

        assertThat(companyService.getCompanyWithEmployees(companyId).getEmployees()).hasSize(0);
        assertThat(employeeService.getEmployee(employeeId).getCompany()).isEqualTo(null);


    }

    @Test
    public void updateEmployeeListTest() {

        Position position = createPosition();
        Company company = new Company();
        long companyId = createCompany(company).getId();
       company.setEmployees(List.of(createEmployee(new Employee(), position), createEmployee(new Employee(), position), createEmployee(new Employee(), position)) );
       List<Employee> newEmployees = new ArrayList<>();
       Employee employee = new Employee();
       employee.setPosition(position);
       Employee employee2 = new Employee();
       employee2.setPosition(position);
       newEmployees.add(employee);
       newEmployees.add(employee2);

       companyService.updateEmployees(companyId, newEmployees);

        Company updatedCompany = companyService.getCompanyWithEmployees(companyId);
        assertThat(updatedCompany.getEmployees()).hasSize(2);
        updatedCompany.getEmployees().forEach(emp ->
                assertThat(emp.getCompany().getId()).isEqualTo(companyId)
        );
        assertThat(updatedCompany.getEmployees()).containsExactlyInAnyOrderElementsOf(newEmployees);


    }

}
