package hu.cubix.hr.norbi.dto;

import java.util.List;

public record CompanyDto(
        Long id,
        String name,
        int registrationNumber,
        String address,
        List<EmployeeDto> employees) {
}
