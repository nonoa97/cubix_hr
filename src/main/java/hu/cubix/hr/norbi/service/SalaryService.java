package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {

    private final EmployeeService employeeService;

    SalaryService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void giveSalaryRaise(Employee employee) {
        employee.setSalary((int) Math.round(
                employee.getSalary() * (100 + employeeService.getPayRaisePercent(employee)) / 100.0
        ));


    }

}
