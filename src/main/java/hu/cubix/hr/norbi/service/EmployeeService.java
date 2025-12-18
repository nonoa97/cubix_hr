package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface EmployeeService {

    public Employee getEmployee(Long id);
    public List<Employee> getAllEmployees();
    public Employee updateEmployee(Employee employee);
    public Employee createEmployee(Employee employee);
    public Employee save(Employee employee);
    public void deleteEmployee(Long id);
    public List<Employee> getEmployeesBySalaryGraterThan(int salary);
    public int getPayRaisePercent(Employee employee);
    public List<Employee> getEmployeesByJob(String job);
    public Page<Employee> getEmployeesByNameStartingWith(String namePrefix, Pageable pageable);
    public List<Employee> getEmployeesByEmploymentStartDateBetween(LocalDateTime employmentStartDateAfter, LocalDateTime employmentStartDateBefore);
    public List<Employee> findEmployeeByExample(Employee employee);

}
