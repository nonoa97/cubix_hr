package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.EmployeeDto;
import hu.cubix.hr.norbi.dto.JobsAvgSalaries;
import hu.cubix.hr.norbi.mapper.EmployeeMapper;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.repository.EmployeeRepository;
import hu.cubix.hr.norbi.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public List<EmployeeDto> getEmployees() {
            List<Employee> employees = employeeService.getAllEmployees();

            return employeeMapper.employeesToDtos(employees);
    }

    @GetMapping("/{id}")
    public EmployeeDto findById(@PathVariable long id) {
      Employee employee = employeeService.getEmployee(id);
      if(employee == null) {
          throw new ResponseStatusException(HttpStatus.NOT_FOUND);
      }
      return employeeMapper.employeeToDto(employee);
    }


    @PostMapping
    public EmployeeDto createEmployee(@RequestBody @Valid EmployeeDto employeeDto) {
            Employee employee = employeeMapper.dtoToEmployee(employeeDto);
            Employee savedEmployee = employeeService.createEmployee(employee);
            if(savedEmployee == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
            }
            return employeeMapper.employeeToDto(savedEmployee);

    }

    @PutMapping("/{id}")
    public EmployeeDto updateEmployee(@PathVariable long id, @RequestBody @Valid EmployeeDto employeeDto) {
       EmployeeDto empDto = new EmployeeDto(id, employeeDto.name(), employeeDto.position(), employeeDto.salary(),  employeeDto.employmentStartDate(), employeeDto.company());
       Employee employee = employeeMapper.dtoToEmployee(empDto);
       Employee updatedEmployee = employeeService.updateEmployee(employee);
       if(updatedEmployee == null) {
           throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
       }
       return employeeMapper.employeeToDto(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable long id) {
       employeeService.deleteEmployee(id);

    }

       @GetMapping("/salary/{salary}")
      public List<EmployeeDto> findBySalaryGreaterThan(@PathVariable int salary) {
        List<Employee> employees = employeeService.getEmployeesBySalaryGraterThan(salary);
        return employeeMapper.employeesToDtos(employees);
   }

   @GetMapping("/job/{job}")
    public List<EmployeeDto> findByJob(@PathVariable String job){
        List<Employee> employees = employeeService.getEmployeesByJob(job);
        return employeeMapper.employeesToDtos(employees);
    }

    @GetMapping("/prefix/{prefix}")
    public List<EmployeeDto> findByNamePrefix(@PathVariable String prefix, @SortDefault("id") Pageable pageable) {

        Page<Employee> employees = employeeService.getEmployeesByNameStartingWith(prefix, pageable);
        return employeeMapper.employeesToDtos(employees.getContent());

    }

    @GetMapping("/after/{after}/before/{before}")
    public List<EmployeeDto> findByEmploymentStartDateBetween(@PathVariable LocalDateTime after, @PathVariable LocalDateTime before){
        List<Employee> employees = employeeService.getEmployeesByEmploymentStartDateBetween(after, before);
        return employeeMapper.employeesToDtos(employees);
    }

    @GetMapping("/avg/{id}")
    public List<JobsAvgSalaries>get(@PathVariable long id){
        return employeeRepository.findAvgSalariesByJobTitle(id);

    }

    @PostMapping("/findbyexample")
    public List<EmployeeDto> findByExample(@RequestBody EmployeeDto employeeDto){
        Employee employee = employeeMapper.dtoToEmployee(employeeDto);
        return employeeMapper.employeesToDtos(employeeService.findEmployeeByExample(employee));
    }

}
