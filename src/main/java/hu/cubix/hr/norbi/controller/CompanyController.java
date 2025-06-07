package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.CompanyDto;
import hu.cubix.hr.norbi.dto.EmployeeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    public List<CompanyDto> companies = new ArrayList<>(Arrays.asList(
            new CompanyDto(
                    1L,
                    "Company A",
                    123,
                    "Budapest, Fő utca 1.",
                    Arrays.asList(
                            new EmployeeDto(1, "Name 1", "Developer 1", 100, LocalDateTime.of(2003, 1, 1, 0, 0)),
                            new EmployeeDto(2, "Name 2", "Developer 2", 100, LocalDateTime.of(2009, 6, 1, 0, 0))
                    )
            ),
            new CompanyDto(
                    2L,
                    "Company B",
                    456,
                    "Debrecen, Kossuth tér 2.",
                    Arrays.asList(
                            new EmployeeDto(3, "Name 3", "Developer 3", 100, LocalDateTime.of(2014, 5, 1, 0, 0)),
                            new EmployeeDto(4, "Name 4", "Developer 4", 100, LocalDateTime.of(2018, 4, 1, 0, 0))
                    )
            ),
            new CompanyDto(
                    3L,
                    "Company C",
                    789,
                    "Szeged, Tisza utca 3.",
                    Arrays.asList(
                            new EmployeeDto(5, "Name 5", "Developer 5", 100, LocalDateTime.of(2021, 1, 1, 0, 0)),
                            new EmployeeDto(6, "Name 6", "Developer 6", 100, LocalDateTime.of(2023, 5, 1, 0, 0))
                    )
            )
    ));


    @GetMapping("/getall")
    public ResponseEntity<List<CompanyDto>> getCompanies(@RequestParam(required = false) boolean full) {
        if(full) {
            return ResponseEntity.ok(companies);
        }else {
            List<CompanyDto> companiesData = companies.stream().map(c -> new CompanyDto(
                    c.getId(),
                    c.getName(),
                    c.getRegistrationNumber(),
                    c.getAddress(),
                    null
            )).toList();
            return ResponseEntity.ok(companiesData);
        }

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<CompanyDto> getCompanyById(@PathVariable long id, @RequestParam(required = false) boolean full) {
        CompanyDto companyDto = companies.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
        if(companyDto == null) {
            return ResponseEntity.notFound().build();
        }else if(full) {
            return ResponseEntity.ok(companyDto);
        }
        return ResponseEntity.ok(new CompanyDto(companyDto.getId(),
                                                companyDto.getName(),
                                                companyDto.getRegistrationNumber(),
                                                companyDto.getAddress(),
                                      null));

    }

    @PostMapping("/create")
    public ResponseEntity<CompanyDto> createCompany(@RequestBody CompanyDto companyDto) {
        if(companies.stream().anyMatch(c -> c.getId() == companyDto.getId())) {
            return ResponseEntity.badRequest().build();
        }
        companies.add(companyDto);
        return ResponseEntity.ok(companyDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CompanyDto> updateCompany(@PathVariable long id, @RequestBody CompanyDto companyDtoRequest) {
        CompanyDto companyDto = companies.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
        if(companyDto == null) {
            return ResponseEntity.notFound().build();
        } else{
            companyDto.setName(companyDtoRequest.getName());
            companyDto.setRegistrationNumber(companyDtoRequest.getRegistrationNumber());
            companyDto.setAddress(companyDtoRequest.getAddress());
            companyDto.setEmployees(companyDtoRequest.getEmployees());
            return ResponseEntity.ok(companyDto);
        }
    }


    @DeleteMapping("/delete/{id}")
    public void deleteCompany(@PathVariable long id) {
        companies.removeIf(c -> c.getId() == id);
    }

    @PostMapping("/add-new-employee/{id}")
    public ResponseEntity<CompanyDto> addNewEmployee(@PathVariable long id, @RequestBody EmployeeDto employeeDto) {
        CompanyDto companyDto = companies.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
        if(companyDto == null) {
            return ResponseEntity.notFound().build();
        }
        companyDto.getEmployees().add(employeeDto);
        return ResponseEntity.ok(companyDto);
    }

    @DeleteMapping("delete-employee/{companyId}/{employeeId}")
    public void deleteEmployee(@PathVariable long companyId, @PathVariable long employeeId) {
        CompanyDto companyDto = companies.stream().filter(c -> c.getId() == companyId).findFirst().orElse(null);
        companyDto.getEmployees().removeIf(e -> e.getId() == employeeId);

    }

    @PutMapping("update-employees/{id}")
    public ResponseEntity<CompanyDto> updateEmployeeList(@PathVariable long id,
                                                         @RequestBody List<EmployeeDto> employeeDtoList) {

        CompanyDto companyDto = companies.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
        if(companyDto == null) {
            return ResponseEntity.notFound().build();
        }
        companyDto.setEmployees(employeeDtoList);
        return ResponseEntity.ok(companyDto);

    }





}
