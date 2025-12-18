package hu.cubix.hr.norbi.mapper;

import hu.cubix.hr.norbi.dto.EmployeeDto;
import hu.cubix.hr.norbi.model.Employee;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {


    @Mapping(target = "position", source = "position.name")
    @Mapping(target = "company.employees", ignore = true)
    public EmployeeDto employeeToDto(Employee employee);

    @InheritInverseConfiguration
    public Employee dtoToEmployee(EmployeeDto employeeDto);

    public List<EmployeeDto> employeesToDtos(List<Employee> employees);

    public List<Employee> dtosToEmployees(List<EmployeeDto> employeeDtos);
}
