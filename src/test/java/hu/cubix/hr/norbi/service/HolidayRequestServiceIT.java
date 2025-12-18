package hu.cubix.hr.norbi.service;


import hu.cubix.hr.norbi.dto.HolidayRequestExampleDto;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.model.HolidayRequest;
import hu.cubix.hr.norbi.model.HolidayStatus;
import hu.cubix.hr.norbi.repository.EmployeeRepository;
import hu.cubix.hr.norbi.repository.HolidayRequestRepository;
import hu.cubix.hr.norbi.security.HrUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@SpringBootTest
@AutoConfigureTestDatabase
public class HolidayRequestServiceIT {

    @Autowired
    HolidayRequestService holidayRequestService;
    @Autowired
    HolidayRequestRepository holidayRequestRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    public Employee createEmployee() {
        Employee employee = new Employee();
        employee.setName("test name");
        employee.setUserName("testuser");
        employee.setPassword("password");
        return employee;
    }

    public HolidayRequest createHolidayRequest(Employee employee) {
        HolidayRequest holidayRequest = new HolidayRequest();
        holidayRequest.setEmployee(employee);
        holidayRequest.setStartDate(LocalDateTime.now().plusDays(1));
        holidayRequest.setEndDate(LocalDateTime.now().plusDays(4));
        return holidayRequest;
    }

    private void setAuthentication(Employee employee) {
        HrUser user = new HrUser(
                employee.getUserName() != null ? employee.getUserName() : "testuser",
                employee.getPassword() != null ? employee.getPassword() : "password",
                List.of(new SimpleGrantedAuthority("user")),
                employee
        );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());

        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    @BeforeEach
    void setUp() {

        holidayRequestRepository.deleteAll();
        employeeRepository.deleteAll();
    }


    @Test
    void testFindAll() {
        Employee employee = employeeRepository.save(createEmployee());
        HolidayRequest request1 = createHolidayRequest(employee);
        HolidayRequest request2 = createHolidayRequest(employee);

        setAuthentication(employee);

        holidayRequestService.create(request1);
        holidayRequestService.create(request2);


        List<HolidayRequest> requests = holidayRequestService.findAll();


        assertThat(requests.size()).isGreaterThanOrEqualTo(2);
    }

    @Test
    void testFindHolidayRequest() {
        Employee employee = employeeRepository.save(createEmployee());
        HolidayRequest holidayRequest = createHolidayRequest(employee);
        setAuthentication(employee);

        HolidayRequest saved = holidayRequestService.create(holidayRequest);


        Optional<HolidayRequest> found = holidayRequestService.findHolidayRequest(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(saved.getId());
    }

    @Test
    void testCreateHolidayRequest() {

        Employee employee = employeeRepository.save(createEmployee());
        setAuthentication(employee);

        HolidayRequest holidayRequest = new HolidayRequest();
        LocalDateTime startDate = LocalDateTime.now().plusDays(1);
        LocalDateTime endDate = LocalDateTime.now().plusDays(4);
        holidayRequest.setStartDate(startDate);
        holidayRequest.setEndDate(endDate);


        LocalDateTime beforeCreate = LocalDateTime.now();


        HolidayRequest saved = holidayRequestService.create(holidayRequest);

        LocalDateTime afterCreate = LocalDateTime.now();


        assertThat(saved.getId()).isNotEqualTo(0);
        assertThat(saved.getEmployee()).isEqualTo(employee);
        assertThat(saved.getStartDate()).isEqualTo(startDate);
        assertThat(saved.getEndDate()).isEqualTo(endDate);
        assertThat(saved.getStatus()).isEqualTo(HolidayStatus.PENDING);
        assertThat(saved.getRequestedDate()).isNotNull();
        assertThat(saved.getRequestedDate()).isAfterOrEqualTo(beforeCreate);
        assertThat(saved.getRequestedDate()).isBeforeOrEqualTo(afterCreate);
        assertThat(saved.getApprovedDate()).isNull();
        assertThat(saved.getManager()).isNull();


        Optional<HolidayRequest> fromDb = holidayRequestRepository.findById(saved.getId());
        assertThat(fromDb).isPresent();
        assertThat(fromDb.get()).isEqualTo(saved);


        HolidayRequest dbRequest = fromDb.get();
        assertThat(dbRequest.getEmployee().getId()).isEqualTo(employee.getId());
        assertThat(dbRequest.getStartDate()).isCloseTo(startDate, within(1, ChronoUnit.MICROS));
        assertThat(dbRequest.getEndDate()).isCloseTo(endDate, within(1, ChronoUnit.MICROS));
        assertThat(dbRequest.getStatus()).isEqualTo(HolidayStatus.PENDING);
        assertThat(dbRequest.getRequestedDate()).isCloseTo(saved.getRequestedDate(), within(1, ChronoUnit.MICROS));
        assertThat(dbRequest.getApprovedDate()).isNull();
        assertThat(dbRequest.getManager()).isNull();
    }

    @Test
    void testUpdate() {
        Employee employee = employeeRepository.save(createEmployee());
        HolidayRequest holidayRequest = createHolidayRequest(employee);
        setAuthentication(employee);

        HolidayRequest saved = holidayRequestService.create(holidayRequest);


        HolidayRequest updatedRequest = new HolidayRequest();
        LocalDateTime newStartDate = LocalDateTime.now().plusDays(5);
        LocalDateTime newEndDate = LocalDateTime.now().plusDays(10);
        updatedRequest.setStartDate(newStartDate);
        updatedRequest.setEndDate(newEndDate);


        HolidayRequest updated = holidayRequestService.update(updatedRequest, saved.getId());

        assertThat(updated.getStartDate()).isEqualTo(newStartDate);
        assertThat(updated.getEndDate()).isEqualTo(newEndDate);
        assertThat(updated.getStatus()).isEqualTo(HolidayStatus.PENDING);
    }


    @Test
    void testUpdateAlreadyProcessedRequest() {
        Employee manager = createEmployee();
        Employee employee = createEmployee();
        manager.setManagedEmployees(List.of(employee));
        employee.setManager(manager);
        employeeRepository.save(manager);
        employeeRepository.save(employee);

        setAuthentication(employee);

        HolidayRequest holidayRequest = createHolidayRequest(employee);
        HolidayRequest saved = holidayRequestService.create(holidayRequest);
        setAuthentication(manager);


        holidayRequestService.handleRequestStatus(saved.getId(), true);


        setAuthentication(employee);

        HolidayRequest updatedRequest = new HolidayRequest();
        updatedRequest.setStartDate(LocalDateTime.now().plusDays(5));
        updatedRequest.setEndDate(LocalDateTime.now().plusDays(10));


        assertThatThrownBy(() -> {
            holidayRequestService.update(updatedRequest, saved.getId());
        }).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Holiday request has already been processed");
    }

    @Test
    void testDelete() {
        Employee employee = employeeRepository.save(createEmployee());
        HolidayRequest holidayRequest = createHolidayRequest(employee);
        setAuthentication(employee);

        HolidayRequest saved = holidayRequestService.create(holidayRequest);


        holidayRequestService.delete(saved.getId());


        Optional<HolidayRequest> found = holidayRequestService.findHolidayRequest(saved.getId());
        assertThat(found).isEmpty();
    }

    @Test
    void testDeleteAlreadyProcessedRequest() {
        Employee manager = createEmployee();
        Employee employee = createEmployee();
        manager.setManagedEmployees(List.of(employee));
        employee.setManager(manager);
        employeeRepository.save(manager);
        employeeRepository.save(employee);
        HolidayRequest holidayRequest = createHolidayRequest(employee);
        setAuthentication(employee);

        HolidayRequest saved = holidayRequestService.create(holidayRequest);
        setAuthentication(manager);


        holidayRequestService.handleRequestStatus(saved.getId(), true);

        setAuthentication(employee);

        assertThatThrownBy(() -> {
            holidayRequestService.delete(saved.getId());
        }).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Holiday request has already been processed");
    }

    @Test
    void testHandleRequestStatusApprove() {
        Employee manager = createEmployee();
        Employee employee = createEmployee();
        manager.setManagedEmployees(List.of(employee));
        employee.setManager(manager);
        employeeRepository.save(manager);
        employeeRepository.save(employee);
        HolidayRequest holidayRequest = createHolidayRequest(employee);
        setAuthentication(employee);

        HolidayRequest saved = holidayRequestService.create(holidayRequest);
        setAuthentication(manager);


        HolidayRequest approved = holidayRequestService.handleRequestStatus(saved.getId(), true);

        assertThat(approved.getStatus()).isEqualTo(HolidayStatus.APPROVED);
        assertThat(approved.getApprovedDate()).isNotNull();
        assertThat(approved.getManager()).isEqualTo(manager);
    }

    @Test
    void testHandleRequestStatusReject() {
        Employee manager = createEmployee();
        Employee employee = createEmployee();
        manager.setManagedEmployees(List.of(employee));
        employee.setManager(manager);
        employeeRepository.save(manager);
        employeeRepository.save(employee);
        HolidayRequest holidayRequest = createHolidayRequest(employee);

        setAuthentication(employee);

        HolidayRequest saved = holidayRequestService.create(holidayRequest);

        setAuthentication(manager);


        HolidayRequest rejected = holidayRequestService.handleRequestStatus(saved.getId(), false);

        assertThat(rejected.getStatus()).isEqualTo(HolidayStatus.REJECTED);
        assertThat(rejected.getApprovedDate()).isNotNull();
        assertThat(rejected.getManager()).isEqualTo(manager);
    }

    @Test
    void testFindByExamle() {

        Employee employee1 = new Employee();
        employee1.setName("Test Employee 1");
        employee1.setUserName("testuser");
        employee1.setPassword("password");


        Employee employee2 = new Employee();
        employee2.setName("Employee 2");
        employee2.setUserName("testuser");
        employee2.setPassword("password");



        Employee manager1 = new Employee();
        manager1.setName("Test Manager 1");
        manager1.setUserName("testuser");
        manager1.setPassword("password");


        Employee manager2 = new Employee();
        manager2.setName("Manager");
        manager2.setUserName("testuser");
        manager2.setPassword("password");


        employee1.setManager(manager1);
        employee2.setManager(manager2);
        manager1.setManagedEmployees(List.of(employee1));
        manager2.setManagedEmployees(List.of(employee2));
        manager1 = employeeRepository.save(manager1);
        manager2 = employeeRepository.save(manager2);
        employee1 = employeeRepository.save(employee1);
        employee2 = employeeRepository.save(employee2);


        LocalDateTime now = LocalDateTime.now();


        setAuthentication(employee1);
        HolidayRequest request1 = new HolidayRequest();
        request1.setEmployee(employee1);
        request1.setStartDate(now.plusDays(1));
        request1.setEndDate(now.plusDays(3));
        request1 = holidayRequestService.create(request1);

        setAuthentication(employee2);
        HolidayRequest request2 = new HolidayRequest();
        request2.setEmployee(employee2);
        request2.setStartDate(now.plusDays(5));
        request2.setEndDate(now.plusDays(10));
        request2 = holidayRequestService.create(request2);


        HolidayRequest request3 = new HolidayRequest();
        request3.setEmployee(employee1);
        request3.setStartDate(now.plusDays(15));
        request3.setEndDate(now.plusDays(20));
        setAuthentication(employee1);
        request3 = holidayRequestService.create(request3);
        setAuthentication(manager1);
        request3 = holidayRequestService.handleRequestStatus(request3.getId(), true);


        HolidayRequest request4 = new HolidayRequest();
        request4.setEmployee(employee2);
        request4.setStartDate(now.plusDays(25));
        request4.setEndDate(now.plusDays(30));
        setAuthentication(employee2);
        request4 = holidayRequestService.create(request4);
        setAuthentication(manager2);
        request4 = holidayRequestService.handleRequestStatus(request4.getId(), false);




        HolidayRequestExampleDto statusFilter = new HolidayRequestExampleDto(
                "PENDING", null, null, null, null, null, null
        );

        Page<HolidayRequest> pendingResults = holidayRequestService.findByExample(statusFilter, Pageable.unpaged());
        assertThat(pendingResults.getContent()).hasSize(2);
        assertThat(pendingResults.getContent()).extracting("status")
                .containsOnly(HolidayStatus.PENDING);


        HolidayRequestExampleDto approvedFilter = new HolidayRequestExampleDto(
                "APPROVED", null, null, null, null, null, null
        );

        Page<HolidayRequest> approvedResults = holidayRequestService.findByExample(approvedFilter, Pageable.unpaged());
        assertThat(approvedResults.getContent()).hasSize(1);
        assertThat(approvedResults.getContent().get(0).getStatus()).isEqualTo(HolidayStatus.APPROVED);


        HolidayRequestExampleDto rejectedFilter = new HolidayRequestExampleDto(
                "REJECTED", null, null, null, null, null, null
        );

        Page<HolidayRequest> rejectedResults = holidayRequestService.findByExample(rejectedFilter, Pageable.unpaged());
        assertThat(rejectedResults.getContent()).hasSize(1);
        assertThat(rejectedResults.getContent().get(0).getStatus()).isEqualTo(HolidayStatus.REJECTED);


        HolidayRequestExampleDto employeeFilter = new HolidayRequestExampleDto(
                null, "Emp", null, null, null, null, null
        );

        Page<HolidayRequest> employeeResult = holidayRequestService.findByExample(employeeFilter, Pageable.unpaged());
        assertThat(employeeResult.getContent()).hasSize(2);
        assertThat(employeeResult.getContent()).extracting("employee.name")
                .allMatch(name -> ((String)name).startsWith("Emp"));


        HolidayRequestExampleDto managerFilter = new HolidayRequestExampleDto(
                null, null, "M", null, null, null, null
        );

        Page<HolidayRequest> managerResults = holidayRequestService.findByExample(managerFilter, Pageable.unpaged());
        assertThat(managerResults.getContent()).hasSize(1);
        assertThat(managerResults.getContent().get(0).getManager().getName()).startsWith("M");


        HolidayRequestExampleDto createDateRangeFilter = new HolidayRequestExampleDto(
                null, null, null,
                now.minusDays(1),
                now.plusDays(1),
                null, null
        );

        Page<HolidayRequest> dateRangeResults = holidayRequestService.findByExample(createDateRangeFilter, Pageable.unpaged());
        assertThat(dateRangeResults.getContent()).hasSize(4);


        HolidayRequestExampleDto holidayRangeFilter = new HolidayRequestExampleDto(
                null, null, null, null, null,
                now.plusDays(2),
                now.plusDays(6)
        );

        Page<HolidayRequest> holidayRangeResults = holidayRequestService.findByExample(holidayRangeFilter, Pageable.unpaged());
        assertThat(holidayRangeResults.getContent()).hasSize(2);


        HolidayRequestExampleDto noMatchFilter = new HolidayRequestExampleDto(
                "APPROVED", "Man", null, null, null, null, null
        );

        Page<HolidayRequest> noMatchResults = holidayRequestService.findByExample(noMatchFilter, Pageable.unpaged());
        assertThat(noMatchResults.getContent()).isEmpty();
    }



}
