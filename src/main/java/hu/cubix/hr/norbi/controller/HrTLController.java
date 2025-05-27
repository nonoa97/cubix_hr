package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class HrTLController {

    private List<Employee> employees = new ArrayList<>();

    {
        employees.add(new Employee(1, "Developer 1", 100, LocalDateTime.of(2003, 1, 1, 0, 0)));   // 21+ év
        employees.add(new Employee(2, "Developer 2", 100, LocalDateTime.of(2009, 6, 1, 0, 0)));   // 15+ év
        employees.add(new Employee(3, "Developer 3", 100, LocalDateTime.of(2014, 5, 1, 0, 0)));   // 10+ év
        employees.add(new Employee(4, "Developer 4", 100, LocalDateTime.of(2018, 4, 1, 0, 0)));   // 6+ év
        employees.add(new Employee(5, "Developer 5", 100, LocalDateTime.of(2021, 1, 1, 0, 0)));   // 3+ év
        employees.add(new Employee(6, "Developer 6", 100, LocalDateTime.of(2023, 5, 1, 0, 0)));   // 1 év
    }


    @GetMapping("/")
    public String home(Map<String, Object> model) {
        model.put("employees", employees);
        model.put("newEmployee", new Employee());
        return "index";

    }

    @PostMapping("/employee")
    public String createEmployee(@ModelAttribute Employee employee) {
        employees.add(employee);
        return "redirect:/";
    }

}
