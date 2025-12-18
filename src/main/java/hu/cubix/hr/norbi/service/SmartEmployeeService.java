package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.config.HrConfigurationProperties;
import hu.cubix.hr.norbi.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;

public class SmartEmployeeService extends AbstractEmployeeService {

    @Autowired
    private  HrConfigurationProperties config;




    @Override
    public int getPayRaisePercent(Employee employee) {


        long months = ChronoUnit.MONTHS.between(employee.getEmploymentStartDate(), LocalDateTime.now());
        double years = months / 12.0;

        return config.getRaise().getRules().stream()
                .filter(rule -> years >= rule.getMinYears())
                .max(Comparator.comparing(HrConfigurationProperties.Raise.Rule::getMinYears))
                .map(HrConfigurationProperties.Raise.Rule::getPercent)
                .orElse(0);


    }


}
