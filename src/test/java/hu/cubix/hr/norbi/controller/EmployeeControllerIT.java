package hu.cubix.hr.norbi.controller;


import hu.cubix.hr.norbi.dto.EmployeeDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.assertj.core.api.Assertions.assertThat;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@SpringBootTest( webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EmployeeControllerIT {

    @Autowired
    WebTestClient webTestClient;

    private static final String BASE_URL = "/api/employees";

    private EmployeeDto createEmployee( ) {

        List<EmployeeDto> employeesBefore = getAllEmployees();
        long newId;

        EmployeeDto employeeDto = new EmployeeDto(0L, "test name", "test job", 1000,  LocalDateTime.of(2023, 5, 1, 0, 0), null);



      employeeDto =  webTestClient.post()
                .uri(BASE_URL)
                .bodyValue(employeeDto)
                .exchange()
                .expectStatus().isOk().expectBody(EmployeeDto.class).returnResult().getResponseBody();
        return employeeDto;
    }

    private void createEmployeeWithBadRequest(EmployeeDto employeeDto){
        webTestClient.post()
                .uri(BASE_URL)
                .bodyValue(employeeDto)
                .exchange()
                .expectStatus().isBadRequest();
    }

    private void updateEmployeeWithBadRequest(EmployeeDto original, EmployeeDto updated){
        webTestClient.put()
                .uri(BASE_URL+"/{id}", original.id())
                .bodyValue(updated)
                .exchange()
                .expectStatus().isBadRequest();

    }

    private List<EmployeeDto> getAllEmployees() {
        List<EmployeeDto> employees = webTestClient.get()
                .uri(BASE_URL)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(EmployeeDto.class)
                .returnResult()
                .getResponseBody();
        Collections.sort(employees, Comparator.comparing(EmployeeDto::id));
        return employees;

    }

    @Test
    void testCreateEmployeeIsListed() {
        List<EmployeeDto> employeesBefore = getAllEmployees();

        EmployeeDto employee = createEmployee();

        List<EmployeeDto> employeesAfter = getAllEmployees();

        assertThat(employeesBefore.subList(0, employeesBefore.size()))
                .usingRecursiveFieldByFieldElementComparator()
                .containsExactlyElementsOf(employeesBefore);
        assertThat(employeesAfter.get(employeesAfter.size()-1))
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(employee);

    }

    @Test
    void testUpdateEmployee(){

        EmployeeDto employee = createEmployee();


        EmployeeDto updated = new EmployeeDto(employee.id(), "updated test name", "updated test job", 10000, LocalDateTime.of(2024, 7, 6, 0, 0), null);
        webTestClient.put()
                .uri(BASE_URL+"/{id}", employee.id())
                .bodyValue(updated)
                .exchange()
                .expectStatus().isOk()
                .expectBody(EmployeeDto.class)
                .value(
                        e -> {
                            assertThat(e.id()).isEqualTo(employee.id());
                            assertThat(e.name()).isEqualTo(updated.name());
                            assertThat(e.position()).isEqualTo(updated.position());
                            assertThat(e.salary()).isEqualTo(updated.salary());
                            assertThat(e.employmentStartDate()).isEqualTo(updated.employmentStartDate());
                        });

        List<EmployeeDto> employeesAfter = getAllEmployees();
        assertThat(employeesAfter.get(employeesAfter.size()-1))
                .usingRecursiveComparison()
                .isEqualTo(updated);
    }

//    @Test
//    void testCreateEmployeeWithExistingId(){
//
//        EmployeeDto employee = new EmployeeDto(1, "test name", "test job", 1000, 1L,LocalDateTime.of(2023, 5, 1, 0, 0));
//
//        createEmployeeWithBadRequest(employee);
//
//    }

    @Test
    void testCreateEmployeeWithEmptyName(){


        EmployeeDto employee = new EmployeeDto(0, "", "test job", 1000, LocalDateTime.of(2023, 5, 1, 0, 0), null);

        createEmployeeWithBadRequest(employee);

    }

    @Test
    void testCreateEmployeeWithEmptyJob(){


        EmployeeDto employee = new EmployeeDto(0, "test name", "", 1000, LocalDateTime.of(2023, 5, 1, 0, 0), null);

        createEmployeeWithBadRequest(employee);

    }

    @Test
    void testCreateEmployeeWithNegativeSalary(){



        EmployeeDto employee = new EmployeeDto(0, "test name", "test job", -1000, LocalDateTime.of(2023, 5, 1, 0, 0), null);

        createEmployeeWithBadRequest(employee);

    }

    @Test
    void testCreateEmployeeWithFutureStartDate(){



        EmployeeDto employee = new EmployeeDto(0, "test name", "test job", 1000, LocalDateTime.of(2033, 5, 1, 0, 0), null);

        createEmployeeWithBadRequest(employee);

    }

    @Test
    void testUpdateEmployeeWithNotExistingId(){

        List<EmployeeDto> employeesBefore = getAllEmployees();
        long newId = 1000;
        if(employeesBefore.size()> 0)
            newId = employeesBefore.get(employeesBefore.size()-1).id() + 1;




        EmployeeDto updated = new EmployeeDto(newId, "updated test name", "updated test job", 10000,  LocalDateTime.of(2024, 7, 6, 0, 0), null);
        webTestClient.put()
                .uri(BASE_URL+"/{id}", newId)
                .bodyValue(updated)
                .exchange()
                .expectStatus().isBadRequest();

    }

    @Test
    void testUpdateEmployeeWithEmptyName(){

        EmployeeDto employee = createEmployee();


        EmployeeDto updated = new EmployeeDto(employee.id(), "", "updated test job", 10000, LocalDateTime.of(2024, 7, 6, 0, 0), null);
        updateEmployeeWithBadRequest(employee, updated);

    }


    @Test
    void testUpdateEmployeeWithEmptyJob(){

        EmployeeDto employee = createEmployee();


        EmployeeDto updated = new EmployeeDto(employee.id(), "updated test name", "", 10000,  LocalDateTime.of(2024, 7, 6, 0, 0), null);
        updateEmployeeWithBadRequest(employee, updated);

    }

    @Test
    void testUpdateEmployeeWithNegativeSalary(){

        EmployeeDto employee = createEmployee();


        EmployeeDto updated = new EmployeeDto(employee.id(), "updated test name", "updated test job", -10000,  LocalDateTime.of(2024, 7, 6, 0, 0), null);
        updateEmployeeWithBadRequest(employee, updated);

    }

    @Test
    void testUpdateEmployeeWithFutureStartDate(){

        EmployeeDto employee = createEmployee();


        EmployeeDto updated = new EmployeeDto(employee.id(), "updated test name", "updated test job", 10000, LocalDateTime.of(2034, 7, 6, 0, 0), null);
        updateEmployeeWithBadRequest(employee, updated);

    }


}
