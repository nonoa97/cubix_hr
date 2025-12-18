package hu.cubix.hr.norbi.controller;


import hu.cubix.hr.norbi.dto.RaiseMinSalaryRequest;
import hu.cubix.hr.norbi.model.CompanyPosition;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.service.EmployeeService;
import hu.cubix.hr.norbi.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary")
public class SalaryController {

    private final EmployeeService employeeService;

    @Autowired
    private SalaryService salaryService;

    public SalaryController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/get")
    public ResponseEntity<String> getSalaryRaisePercent(@RequestBody Employee employee) {

    return ResponseEntity.ok(employeeService.getPayRaisePercent(employee) + " %");
    }

    @PostMapping("/raiseminsalary")
    public String raiseSalary(@RequestBody RaiseMinSalaryRequest request) {
        CompanyPosition cp = salaryService.raiseSalary(request);
        return "The new minimum salary for the position " + request.jobName() +
                " at company " + cp.getCompany().getName() + " is " + request.newMinSalary();

    }

}
