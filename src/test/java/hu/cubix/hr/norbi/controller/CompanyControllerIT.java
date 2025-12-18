package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.CompanyDto;
import hu.cubix.hr.norbi.dto.EmployeeDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest( webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase
public class CompanyControllerIT {

    @Autowired
    WebTestClient webTestClient;

    private static final String BASE_URL = "/api/company";

    public CompanyDto createCompany(){
        CompanyDto companyDto = new CompanyDto(null, "Test Company", 12, "Test Address", null);

        companyDto =  webTestClient.post()
                .uri(BASE_URL)
                .bodyValue(companyDto)
                .exchange()
                .expectStatus().isOk().expectBody(CompanyDto.class).returnResult().getResponseBody();
        return companyDto;
    }

    public List<EmployeeDto> getCompanyAllEmployees(CompanyDto companyDto) {

        CompanyDto company;

        company = webTestClient.get()
                .uri(BASE_URL+"/{id}?full=true", companyDto.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(CompanyDto.class)
                .returnResult()
                .getResponseBody();
        List<EmployeeDto> employees = new ArrayList<>();
        if(company != null && company.employees() != null) {
            employees = company.employees();
            Collections.sort(employees, Comparator.comparing(EmployeeDto::id));
        }

        return  employees;

    }

    public CompanyDto addEmployee(CompanyDto companyDto, EmployeeDto employeeDto) {

        CompanyDto response =  webTestClient.post()
                .uri(BASE_URL+"/add-new-employee/{companyId}", companyDto.id())
                .bodyValue(employeeDto)
                .exchange()
                .expectStatus().isOk().expectBody(CompanyDto.class).returnResult().getResponseBody();

        return response;
    }


    @Test
    void testAddEmployeeToCompany() {
        CompanyDto companyDto = createCompany();

        List<EmployeeDto> employeesBefore = getCompanyAllEmployees(companyDto);


        EmployeeDto employeeDto = new EmployeeDto(0L, "test name", "test job", 1000,  LocalDateTime.of(2023, 5, 1, 0, 0), null);


        CompanyDto response = addEmployee(companyDto, employeeDto);


        List<EmployeeDto> employeesAfter = getCompanyAllEmployees(companyDto);

        assertThat(employeesAfter.subList(0, employeesBefore.size()))
                .usingRecursiveFieldByFieldElementComparator()
                .containsExactlyElementsOf(employeesBefore);

        assertThat(employeesAfter.get(employeesAfter.size()-1))
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(employeeDto);

    }

    @Test
    void testUpdateEmployeesToCompany() {

        CompanyDto companyDto = createCompany();
        EmployeeDto employeeDto = new EmployeeDto(0L, "test name", "test job", 1000, LocalDateTime.of(2023, 5, 1, 0, 0), null);
        CompanyDto response = addEmployee(companyDto, employeeDto);

        List<EmployeeDto> currentEmployees = response.employees();
        assertThat(currentEmployees).isNotEmpty();


        EmployeeDto newEmployee = new EmployeeDto(
                currentEmployees.get(0).id(),
                "updated name",
                "updated job",
                2000,
                LocalDateTime.of(2022, 1, 1, 0, 0),
                null
        );

        List<EmployeeDto> newEmployeesList = new ArrayList<>();
        newEmployeesList.add(newEmployee);


        CompanyDto updatedCompany = webTestClient.put()
                .uri(BASE_URL + "/update-employees/{id}", companyDto.id())
                .bodyValue(newEmployeesList)
                .exchange()
                .expectStatus().isOk()
                .expectBody(CompanyDto.class)
                .returnResult()
                .getResponseBody();


        assertThat(updatedCompany).isNotNull();
        assertThat(updatedCompany.employees()).hasSize(1);
        assertThat(updatedCompany.employees().get(0).name()).isEqualTo("updated name");
        assertThat(updatedCompany.employees().get(0).position()).isEqualTo("updated job");
        assertThat(updatedCompany.employees().get(0).salary()).isEqualTo(2000);


    }

    @Test
    void testDeleteEmployeeFromCompany() {

        CompanyDto companyDto = createCompany();
        EmployeeDto employeeDto = new EmployeeDto(0L, "test name", "test job", 1000, LocalDateTime.of(2023, 5, 1, 0, 0), null);
        CompanyDto response = addEmployee(companyDto, employeeDto);

        List<EmployeeDto> employeesBefore = response.employees();
        long employeeId = employeesBefore.get(employeesBefore.size() - 1).id();

        webTestClient.delete()
                .uri(BASE_URL + "/delete-employee/{companyId}/{employeeId}", companyDto.id(), employeeId)
                .exchange()
                .expectStatus().isOk();

        CompanyDto companyDtoAfterDelete = webTestClient.get()
                .uri(BASE_URL + "/{id}?full=true", companyDto.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(CompanyDto.class)
                .returnResult()
                .getResponseBody();

        List<EmployeeDto> employeesAfter = companyDtoAfterDelete.employees();

        assertThat(employeesAfter).isEmpty();


    }
}
