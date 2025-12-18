package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.CompanyDto;
import hu.cubix.hr.norbi.dto.EmployeeDto;
import hu.cubix.hr.norbi.mapper.CompanyMapper;
import hu.cubix.hr.norbi.mapper.EmployeeMapper;
import hu.cubix.hr.norbi.model.Company;
import hu.cubix.hr.norbi.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {
    @Autowired
    private CompanyMapper companyMapper;
    @Autowired
    private CompanyService companyService;
    @Autowired
    private EmployeeMapper employeeMapper;




    @GetMapping()
    public List<?> getCompanies(@RequestParam(name = "full", defaultValue = "false") boolean full) {

       List<Company> companies = companyService.findAllCompany(full);

       return full
               ? companyMapper.companiesToDtos(companies)
               : companyMapper.companiesToSummaryDtos(companies);
    }


    @GetMapping("/{id}")
    public Object getCompanyById(@PathVariable Long id,
                                 @RequestParam(name = "full", defaultValue = "false") boolean full) {

       Company company =  companyService.findCompany(id, full);
       if(company == null) {
           throw new ResponseStatusException(HttpStatus.NOT_FOUND);
       }
       return full
               ? companyMapper.companyToDto(company)
               : companyMapper.companyToSummaryDto(company);

    }

    @PostMapping()
    public CompanyDto createCompany(@RequestBody CompanyDto companyDto) {
        Company company = companyMapper.dtoToCompany(companyDto);
        Company savedCompany = companyService.createCompany(company);
        if(savedCompany == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return companyMapper.companyToDto(savedCompany);
    }

    @PutMapping("/{id}")
    public CompanyDto updateCompany(@PathVariable long id, @RequestBody CompanyDto companyDto) {
        CompanyDto companyFullRecord = new CompanyDto(
                companyDto.id(),
                companyDto.name(),
                companyDto.registrationNumber(),
                companyDto.address(),
                companyDto.employees());

       Company company = companyMapper.dtoToCompany(companyFullRecord);
       Company updatedCompany = companyService.updateCompany(company);

       if(updatedCompany == null) {
           throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
       }
       return companyMapper.companyToDto(updatedCompany);
    }


    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable long id) {
        companyService.deleteCompany(id);
    }

    @PostMapping("/add-new-employee/{companyId}")
    public CompanyDto addNewEmployee(@PathVariable long companyId, @RequestBody EmployeeDto employeeDto) {
        Company company = companyService.addNewEmployee(companyId, employeeMapper.dtoToEmployee(employeeDto));
        if(company == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return companyMapper.companyToDto(company);

    }

    @DeleteMapping("delete-employee/{companyId}/{employeeId}")
    public void deleteEmployee(@PathVariable long companyId, @PathVariable long employeeId) {
       companyService.removeEmployee(companyId, employeeId);

    }

    @PutMapping("update-employees/{id}")
    public CompanyDto updateEmployeeList(@PathVariable long id,
                                             @RequestBody List<EmployeeDto> employeeDtoList) {

        Company company = companyService.updateEmployees(id,employeeMapper.dtosToEmployees(employeeDtoList));
        if(company == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return companyMapper.companyToDto(company);

    }





}
