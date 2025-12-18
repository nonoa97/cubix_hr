package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.dto.RaiseMinSalaryRequest;
import hu.cubix.hr.norbi.model.CompanyPosition;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.repository.CompanyPositionRepository;
import hu.cubix.hr.norbi.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaryService {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
            private CompanyPositionRepository companyPositionRepository;
    @Autowired
            private EmployeeRepository employeeRepository;

    SalaryService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void giveSalaryRaise(Employee employee) {
        employee.setSalary((int) Math.round(
                employee.getSalary() * (100 + employeeService.getPayRaisePercent(employee)) / 100.0
        ));


    }

//    public CompanyPosition raiseMinimumSalary(RaiseMinSalaryRequest request) {
//
//        CompanyPosition cp = companyPositionRepository.findByPositionNameAndCompanyId(request.jobName(), request.companyId());
//
//        cp.setMinSalary(request.newMinSalary());
//
//        List<Employee> emp = cp.getCompany().getEmployees();
//        emp.forEach(employee -> {
//            if (employee.getSalary() < request.newMinSalary()) {
//                employee.setSalary(request.newMinSalary());
//
//            }
//        });
//        employeeRepository.saveAll(emp);
//
//       return companyPositionRepository.save(cp);
//
//    }

    @Transactional
    public CompanyPosition raiseSalary(RaiseMinSalaryRequest request) {
        employeeRepository.updateSalaries(request.companyId(), request.jobName(), request.newMinSalary());
        return companyPositionRepository.findByPositionNameAndCompanyId(request.jobName(), request.companyId());
    }

}
