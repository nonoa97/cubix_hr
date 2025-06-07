package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class HrTLController {

    private List<Employee> employees = new ArrayList<>();

    {
        employees.add(new Employee(1, "Name 1", "Developer 1", 100, LocalDateTime.of(2003, 1, 1, 0, 0)));   // 21+ év
        employees.add(new Employee(2, "Name 2", "Developer 2", 100, LocalDateTime.of(2009, 6, 1, 0, 0)));   // 15+ év
        employees.add(new Employee(3, "Name 3", "Developer 3", 100, LocalDateTime.of(2014, 5, 1, 0, 0)));   // 10+ év
        employees.add(new Employee(4, "Name 4", "Developer 4", 100, LocalDateTime.of(2018, 4, 1, 0, 0)));   // 6+ év
        employees.add(new Employee(5, "Name 5", "Developer 5", 100, LocalDateTime.of(2021, 1, 1, 0, 0)));   // 3+ év
        employees.add(new Employee(6, "Name 6", "Developer 6", 100, LocalDateTime.of(2023, 5, 1, 0, 0)));   // 1 év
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

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Employee employee = employees.stream().filter( e -> e.getId() == id ).findFirst().orElse(null);
        model.addAttribute("employee", employee);
        return "UpdateEmployeeData";
    }

    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute Employee employee) {
        Employee emp = employees.stream().filter(e -> e.getId() == employee.getId()).findFirst().orElse(null);
        if(emp == null) {
            return "redirect:/";
        }
            emp.setName(employee.getName());
            emp.setJob(employee.getJob());
            emp.setSalary(employee.getSalary());
            emp.setEmploymentStartDate(employee.getEmploymentStartDate());
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employees.removeIf(e -> e.getId() == id);
        return "redirect:/";
    }



}
