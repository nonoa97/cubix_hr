package hu.cubix.hr.norbi;

import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.service.EmployeeService;
import hu.cubix.hr.norbi.service.InitDbService;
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
    InitDbService initDbService;

    public static void main(String[] args) {
        SpringApplication.run(HrApplication.class, args);
    }



    @Override
    public void run(String... args) throws Exception {

        initDbService.clearDb();
        initDbService.initDb();


    }

}
