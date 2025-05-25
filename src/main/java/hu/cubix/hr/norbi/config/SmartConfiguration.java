package hu.cubix.hr.norbi.config;

import hu.cubix.hr.norbi.service.EmployeeService;
import hu.cubix.hr.norbi.service.SmartEmployeeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("smart")
public class SmartConfiguration {
    @Bean
    public EmployeeService employeeService() {return new SmartEmployeeService();}
}
