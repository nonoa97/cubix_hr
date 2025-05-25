package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.model.Employee;


public class DefaultEmployeeService implements EmployeeService {
    @Override
    public int getPayRaisePercent(Employee employee) {
        return 5;

    }
}
