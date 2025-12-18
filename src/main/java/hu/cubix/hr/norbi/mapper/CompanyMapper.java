package hu.cubix.hr.norbi.mapper;

import hu.cubix.hr.norbi.dto.CompanyDto;
import hu.cubix.hr.norbi.dto.EmployeeDto;
import hu.cubix.hr.norbi.model.Company;
import hu.cubix.hr.norbi.model.Employee;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {



    CompanyDto companyToDto(Company company);



    @Mapping(target = "employees", ignore = true)
    @Named("summary")
    CompanyDto companyToSummaryDto(Company company);


    Company dtoToCompany(CompanyDto companyDto);

    List<CompanyDto> companiesToDtos(List<Company> companies);
    @IterableMapping(qualifiedByName = "summary")
    List<CompanyDto> companiesToSummaryDtos(List<Company> companies);

    List<Employee> dtosToEmployees(List<EmployeeDto> newEmployees);

    @Mapping(target = "position", source = "position.name")
    @Mapping(target = "company", ignore = true )
    public EmployeeDto employeeToDto(Employee employee);

    @InheritInverseConfiguration
    public Employee dtoToEmployee(EmployeeDto employeeDto);


}
