package hu.cubix.hr.norbi.service;


import hu.cubix.hr.norbi.model.Company;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.model.Position;
import hu.cubix.hr.norbi.repository.EmployeeRepository;
import hu.cubix.hr.norbi.repository.PositionRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import static hu.cubix.hr.norbi.service.EmployeeSpecifications.*;

import java.time.LocalDateTime;
import java.util.List;

public abstract class AbstractEmployeeService implements EmployeeService {


    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private PositionRepository positionRepository;

    public AbstractEmployeeService() {
        super();
    }


    @Override
    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    @Transactional
    public Employee updateEmployee(Employee employee) {
        if(getEmployee(employee.getId()) == null) {
            return null;
        }
        setPosition(employee);
        return employeeRepository.save(employee);
    }

    @Override
    @Transactional
    public Employee createEmployee(Employee employee) {
        if(getEmployee(employee.getId()) != null) {
            return null;
        }
        setPosition(employee);
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
       employeeRepository.deleteById(id);
    }

    @Override
    public Employee save(Employee employee) {
        setPosition(employee);
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getEmployeesBySalaryGraterThan(int salary) {
        return employeeRepository.findBySalaryGreaterThan(salary);
    }

    @Override
    public int getPayRaisePercent(Employee employee) {
        return 5;
    }

    @Override
    public List<Employee> getEmployeesByJob(String job) {
        return employeeRepository.findByJob(job);

    }

    @Override
    public Page<Employee> getEmployeesByNameStartingWith(String namePrefix, Pageable pageable) {
        return employeeRepository.findByNameStartingWithIgnoreCase(namePrefix, pageable);
    }

    @Override
    public List<Employee> getEmployeesByEmploymentStartDateBetween(LocalDateTime employmentStartDateAfter, LocalDateTime employmentStartDateBefore) {
        return employeeRepository.findByEmploymentStartDateBetween(employmentStartDateAfter, employmentStartDateBefore);
    }

    private void setPosition(Employee employee) {
        Position position = positionRepository.findByName(employee.getPosition().getName());

        if(position == null) {
           position = positionRepository.saveAndFlush(employee.getPosition());
        }
        employee.setPosition(position);

    }

    @Override
    public List<Employee> findEmployeeByExample(Employee employee) {
        long id = employee.getId();
        String name = employee.getName();
        String positionName = employee.getPosition().getName();
        int salary = employee.getSalary();
        LocalDateTime employmentStartDate = employee.getEmploymentStartDate();
        Company company = employee.getCompany();
        String companyName = company == null ? null : company.getName();

       //  Specification<Employee> spec = Specification.where(null);
        // az IDE aláhúzta a where-t hogy 3.5.0 verziótól törlésre van jelölve

        Specification<Employee> spec = noFilter();
        // ezt a megoldást találtam helyette


        if(id > 0) {
            spec = spec.and(hasId(id));
        }
        if(StringUtils.hasLength(name)) {
            spec = spec.and(nameStartsWidth(name));
        }
        if(StringUtils.hasLength(positionName)) {
            spec = spec.and(hasPositionName(positionName));
        }

        if(salary > 0) {
            spec = spec.and(salaryWithinFivePercent(salary));
        }

        if (employmentStartDate != null) {
            spec.and(hasEmploymentDate(employmentStartDate));
        }

        if(StringUtils.hasLength(companyName)) {
            spec = spec.and(companyNameStartsWidth(companyName));
        }

    return employeeRepository.findAll(spec);

    }


}
