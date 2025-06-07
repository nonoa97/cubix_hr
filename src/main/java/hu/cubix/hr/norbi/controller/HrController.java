package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.EmployeeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class HrController {

    private Map<Long, EmployeeDto> employees = new HashMap<>();

    {
        {
            employees.put(1L, new EmployeeDto(1L, "Name 1", "Developer 1", 100, LocalDateTime.of(2003, 1, 1, 0, 0)));
            employees.put(2L, new EmployeeDto(2L, "Name 2","Developer 2", 100, LocalDateTime.of(2009, 6, 1, 0, 0)));
            employees.put(3L, new EmployeeDto(3L, "Name 3","Developer 3", 100, LocalDateTime.of(2014, 5, 1, 0, 0)));
            employees.put(4L, new EmployeeDto(4L, "Name 4","Developer 4", 100, LocalDateTime.of(2018, 4, 1, 0, 0)));
            employees.put(5L, new EmployeeDto(5L, "Name 5","Developer 5", 100, LocalDateTime.of(2021, 1, 1, 0, 0)));
            employees.put(6L, new EmployeeDto(6L, "Name 6","Developer 6", 100, LocalDateTime.of(2023, 5, 1, 0, 0)));
        }

    }

    @GetMapping
    public List<EmployeeDto> getEmployees() {
            return new ArrayList<>(employees.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> findById(@PathVariable long id) {
        EmployeeDto employeeDto = employees.get(id);
        if (employeeDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeDto);
    }

    @GetMapping("/salary/{salary}")
    public List<EmployeeDto> findBySalaryGreaterThan(@PathVariable int salary) {
        return new ArrayList<>(employees.values().stream().filter(e -> salary < e.getSalary()).toList());
    }

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
            if(employees.containsKey(employeeDto.getId())) {
                return ResponseEntity.badRequest().build();
            }
            employees.put(employeeDto.getId(), employeeDto);
            return ResponseEntity.ok(employeeDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable long id, @RequestBody EmployeeDto employeeDto) {
        employeeDto.setId(id);
        if(!employees.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        employees.put(id, employeeDto);
        return ResponseEntity.ok(employeeDto);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable long id) {
        employees.remove(id);

    }
}
