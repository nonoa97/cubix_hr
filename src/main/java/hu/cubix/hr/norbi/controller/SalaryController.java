package hu.cubix.hr.norbi.controller;


import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salary")
public class SalaryController {

    private final EmployeeService employeeService;

    public SalaryController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/get")
    public ResponseEntity<String> getSalaryRaisePercent(@RequestBody Employee employee) {

    return ResponseEntity.ok(employeeService.getPayRaisePercent(employee) + " %");
    }

}
