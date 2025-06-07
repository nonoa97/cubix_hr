package hu.cubix.hr.norbi;

import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.service.SalaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class HrApplication implements CommandLineRunner {

    @Autowired
    SalaryService salaryService;

    public static void main(String[] args) {
        SpringApplication.run(HrApplication.class, args);
    }



    @Override
    public void run(String... args) throws Exception {

        List<Employee> employees = List.of(
                new Employee(1, "Név 1", "Developer 1",     100, LocalDateTime.of(2003, 1, 1, 0, 0)),  // 21+ év
                new Employee(2, "Név 2", "Developer 2",       100, LocalDateTime.of(2009, 6, 1, 0, 0)),  // 15+ év
                new Employee(3, "Név 3", "Developer 3",        100, LocalDateTime.of(2014, 5, 1, 0, 0)),  // 10+ év
                new Employee(4, "Név 4", "Developer 4",           100, LocalDateTime.of(2018, 4, 1, 0, 0)),  // 6+ év
                new Employee(5, "Név 5", "Developer 5",        100, LocalDateTime.of(2021, 1, 1, 0, 0)),  // 3+ év
                new Employee(6, "Név 6","Developer 6",         100, LocalDateTime.of(2023, 5, 1, 0, 0))   // 1 év
        );



        for (Employee employee : employees) {
            salaryService.giveSalaryRaise(employee);
            System.out.println(employee.getSalary());
        }



    }

}
