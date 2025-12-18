package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.model.*;
import hu.cubix.hr.norbi.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InitDbService {

    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
   private EmployeeRepository employeeRepository;
    @Autowired
    private CompanyFormRepository companyFormRepository;
    @Autowired
    private PositionRepository positionRepository;
    @Autowired
    private CompanyPositionRepository companyPositionRepository;
    @Autowired
    private HolidayRequestRepository holidayRequestRepository;
    @Autowired
    PasswordEncoder passwordEncoder;


    public void initDb(){

        //---------- Company ---------------

        Company c1 = new Company();
        c1.setName("Widenex Technologies");
        c1.setRegistrationNumber(10001);
        c1.setAddress("Budapest, Andrássy út 1.");

        Company c2 = new Company();
        c2.setName("FutureSoft Ltd.");
        c2.setRegistrationNumber(10002);
        c2.setAddress("Debrecen, Kossuth tér 2.");

        Company c3 = new Company();
        c3.setName("SmartCorp Solutions");
        c3.setRegistrationNumber(10003);
        c3.setAddress("Szeged, Dóm tér 3.");

        Company c4 = new Company();
        c4.setName("GreenTech Innovations");
        c4.setRegistrationNumber(10004);
        c4.setAddress("Győr, Baross Gábor út 15.");

        Company c5 = new Company();
        c5.setName("NovaData Systems");
        c5.setRegistrationNumber(10005);
        c5.setAddress("Pécs, Király utca 12.");

        //----------- Position ------------

        Position p1 = new Position();
        p1.setName("Java fejlesztő");
        p1.setMinimaQualification(MinimaQualification.UNIVERSITY);


        Position p2 = new Position();
        p2.setName("Tesztmérnök");
        p2.setMinimaQualification(MinimaQualification.HIGH_SCHOOL);


        Position p3 = new Position();
        p3.setName("DevOps mérnök");
        p3.setMinimaQualification(MinimaQualification.UNIVERSITY);


        Position p4 = new Position();
        p4.setName("UX designer");
        p4.setMinimaQualification(MinimaQualification.COLLEGE);


        Position p5 = new Position();
        p5.setName("Frontend fejlesztő");
        p5.setMinimaQualification(MinimaQualification.COLLEGE);

        Position p6 = new Position();
        p6.setName("Manager");
        p6.setMinimaQualification(MinimaQualification.PHD);

        ///--------------- Company Form ----------


        CompanyPosition cp1 = new CompanyPosition();
        cp1.setCompany(c1);
        cp1.setPosition(p1);
        cp1.setMinSalary(400000);

        CompanyPosition mcp1 = new CompanyPosition();
        mcp1.setCompany(c1);
        mcp1.setPosition(p6);
        mcp1.setMinSalary(1400000);

        CompanyPosition mcp2 = new CompanyPosition();
        mcp1.setCompany(c2);
        mcp1.setPosition(p6);
        mcp1.setMinSalary(1400000);

        CompanyPosition mcp3 = new CompanyPosition();
        mcp1.setCompany(c3);
        mcp1.setPosition(p6);
        mcp1.setMinSalary(1400000);

        CompanyPosition mcp4 = new CompanyPosition();
        mcp1.setCompany(c4);
        mcp1.setPosition(p6);
        mcp1.setMinSalary(1400000);

        CompanyPosition mcp5 = new CompanyPosition();
        mcp1.setCompany(c5);
        mcp1.setPosition(p6);
        mcp1.setMinSalary(1400000);

        CompanyPosition cp2 = new CompanyPosition();
        cp2.setCompany(c2);
        cp2.setPosition(p1);
        cp2.setMinSalary(400000);

        CompanyPosition cp3 = new CompanyPosition();
        cp3.setCompany(c3);
        cp3.setPosition(p1);
        cp3.setMinSalary(400000);

        CompanyPosition cp4 = new CompanyPosition();
        cp4.setCompany(c4);
        cp4.setPosition(p2);
        cp4.setMinSalary(400000);

        CompanyPosition cp5 = new CompanyPosition();
        cp5.setCompany(c5);
        cp5.setPosition(p2);
        cp5.setMinSalary(400000);

        CompanyPosition cp6 = new CompanyPosition();
        cp6.setCompany(c1);
        cp6.setPosition(p2);
        cp6.setMinSalary(400000);

        CompanyPosition cp7 = new CompanyPosition();
        cp7.setCompany(c2);
        cp7.setPosition(p3);
        cp7.setMinSalary(400000);

        CompanyPosition cp8 = new CompanyPosition();
        cp8.setCompany(c3);
        cp8.setPosition(p3);
        cp8.setMinSalary(400000);

        CompanyPosition cp9 = new CompanyPosition();
        cp9.setCompany(c4);
        cp9.setPosition(p4);
        cp9.setMinSalary(400000);

        CompanyPosition cp10 = new CompanyPosition();
        cp10.setCompany(c5);
        cp10.setPosition(p5);
        cp10.setMinSalary(400000);


        Employee manager1 = new Employee();
        manager1.setName("Manager 1");
        manager1.setUserName("manager1");
        manager1.setPassword(passwordEncoder.encode("pass"));
        manager1.setPosition(p6);
        manager1.setCompany(c1);
        manager1.setSalary(1400000);
        manager1.setEmploymentStartDate(LocalDateTime.of(2021, 1, 15, 0, 0));

        Employee manager2 = new Employee();
        manager2.setName("Manager 2");
        manager2.setUserName("manager2");
        manager2.setPassword(passwordEncoder.encode("pass"));
        manager2.setPosition(p6);
        manager2.setCompany(c1);
        manager2.setSalary(1400000);
        manager2.setEmploymentStartDate(LocalDateTime.of(2022, 1, 15, 0, 0));

        Employee manager3 = new Employee();
        manager3.setName("Manager 3");
        manager3.setUserName("manager3");
        manager3.setPassword(passwordEncoder.encode("pass"));
        manager3.setPosition(p6);
        manager3.setCompany(c3);
        manager3.setSalary(1400000);
        manager3.setEmploymentStartDate(LocalDateTime.of(2020, 1, 15, 0, 0));

        Employee manager4 = new Employee();
        manager4.setName("Manager 4");
        manager4.setUserName("manager4");
        manager4.setPassword(passwordEncoder.encode("pass"));
        manager4.setPosition(p6);
        manager4.setCompany(c4);
        manager4.setSalary(1400000);
        manager4.setEmploymentStartDate(LocalDateTime.of(2023, 1, 15, 0, 0));

        Employee manager5 = new Employee();
        manager5.setName("Manager 5");
        manager5.setUserName("manager5");
        manager5.setPassword(passwordEncoder.encode("pass"));
        manager5.setPosition(p6);
        manager5.setCompany(c5);
        manager5.setSalary(1400000);
        manager5.setEmploymentStartDate(LocalDateTime.of(2024, 1, 15, 0, 0));


        //------------ Employee ----------------

        Employee e1 = new Employee();
        e1.setName("Kovács Béla");
        e1.setUserName("user1");
        e1.setPassword(passwordEncoder.encode("pass"));
        e1.setPosition(p1);
        e1.setCompany(c1);
        e1.setManager(manager1);
        e1.setSalary(850000);
        e1.setEmploymentStartDate(LocalDateTime.of(2022, 1, 15, 0, 0));

        Employee e2 = new Employee();
        e2.setName("Nagy Anna");
        e2.setUserName("user2");
        e2.setPassword(passwordEncoder.encode("pass"));
        e2.setPosition(p2);
        e2.setCompany(c2);
        e2.setManager(manager2);
        e2.setSalary(720000);
        e2.setEmploymentStartDate(LocalDateTime.of(2023, 3, 20, 0, 0));

        Employee e3 = new Employee();
        e3.setName("Szabó Zoltán");
        e3.setUserName("user3");
        e3.setPassword(passwordEncoder.encode("pass"));
        e3.setPosition(p3);
        e3.setManager(manager3);
        e3.setCompany(c3);
        e3.setSalary(950000);
        e3.setEmploymentStartDate(LocalDateTime.of(2021, 5, 1, 0, 0));

        Employee e4 = new Employee();
        e4.setName("Tóth Eszter");
        e4.setUserName("user4");
        e4.setPassword(passwordEncoder.encode("pass"));
        e4.setPosition(p4);
        e4.setCompany(c4);
        e4.setManager(manager4);
        e4.setSalary(780000);
        e4.setEmploymentStartDate(LocalDateTime.of(2024, 2, 10, 0, 0));

        Employee e5 = new Employee();
        e5.setName("Varga László");
        e5.setUserName("user5");
        e5.setPassword(passwordEncoder.encode("pass"));
        e5.setPosition(p5);
        e5.setCompany(c5);
        e5.setManager(manager5);
        e5.setSalary(800000);
        e5.setEmploymentStartDate(LocalDateTime.of(2023, 9, 5, 0, 0));

        Employee e6 = new Employee();
        e6.setName("Farkas Dóra");
        e6.setUserName("user6");
        e6.setPassword(passwordEncoder.encode("pass"));
        e6.setPosition(p1);
        e6.setCompany(c1);
        e6.setManager(manager1);
        e6.setSalary(1000000);
        e6.setEmploymentStartDate(LocalDateTime.of(2022, 7, 1, 0, 0));

        Employee e7 = new Employee();
        e7.setName("Horváth Ádám");
        e7.setUserName("user7");
        e7.setPassword(passwordEncoder.encode("pass"));
        e7.setPosition(p2);
        e7.setCompany(c2);
        e7.setManager(manager2);
        e7.setSalary(600000);
        e7.setEmploymentStartDate(LocalDateTime.of(2023, 1, 10, 0, 0));

        Employee e8 = new Employee();
        e8.setName("Molnár Edit");
        e8.setUserName("user8");
        e8.setPassword(passwordEncoder.encode("pass"));
        e8.setPosition(p3);
        e8.setCompany(c3);
        e8.setManager(manager3);
        e8.setSalary(650000);
        e8.setEmploymentStartDate(LocalDateTime.of(2022, 10, 18, 0, 0));

        Employee e9 = new Employee();
        e9.setName("Kiss Gergő");
        e9.setUserName("user9");
        e9.setPassword(passwordEncoder.encode("pass"));
        e9.setPosition(p4);
        e9.setCompany(c4);
        e9.setManager(manager4);
        e9.setSalary(890000);
        e9.setEmploymentStartDate(LocalDateTime.of(2021, 6, 30, 0, 0));

        Employee e10 = new Employee();
        e10.setName("Balogh Nóra");
        e10.setUserName("user10");
        e10.setPassword(passwordEncoder.encode("pass"));
        e10.setPosition(p5);
        e10.setCompany(c5);
        e10.setManager(manager5);
        e10.setSalary(720000);
        e10.setEmploymentStartDate(LocalDateTime.of(2024, 5, 2, 0, 0));

        // ---------- Company Form -----------------------

        CompanyForm cf1 = new CompanyForm();
        cf1.setCompanyForm("LLC");

        CompanyForm cf2 = new CompanyForm();
        cf2.setCompanyForm("Corporation");

        CompanyForm cf3 = new CompanyForm();
        cf3.setCompanyForm("Limited Partnership");



        c1.setEmployees(List.of(e1, e2));
        c1.setCompanyForm(cf1);
        c2.setEmployees(List.of(e3, e4));
        c2.setCompanyForm(cf2);
        c3.setEmployees(List.of(e5, e6));
        c3.setCompanyForm(cf3);
        c4.setEmployees(List.of(e7, e8));
        c4.setCompanyForm(cf1);
        c5.setEmployees(List.of(e9, e10));
        c5.setCompanyForm(cf2);
        manager1.setManagedEmployees(List.of(e1, e6));
        manager2.setManagedEmployees(List.of(e2, e7));
        manager3.setManagedEmployees(List.of(e3, e8));
        manager4.setManagedEmployees(List.of(e4, e9));
        manager5.setManagedEmployees(List.of(e5, e10));


        positionRepository.saveAll(List.of(p1, p2, p3, p4, p5, p6));
        companyFormRepository.saveAll(List.of(cf1, cf2, cf3));

        companyRepository.saveAll(List.of(c1, c2, c3, c4, c5));

        employeeRepository.saveAll(List.of(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, manager1, manager2, manager3, manager4, manager5));
        companyPositionRepository.saveAll(List.of(cp1, cp2, cp3, cp4, cp5, cp6, cp7, cp8, cp9, cp10, mcp1, mcp2, mcp3, mcp4, mcp5));








    }

    public void clearDb(){
        companyPositionRepository.deleteAllInBatch();
        holidayRequestRepository.deleteAllInBatch();
        employeeRepository.deleteAllInBatch();
        companyRepository.deleteAllInBatch();
        positionRepository.deleteAllInBatch();
        companyFormRepository.deleteAllInBatch();

    }
}
