package hu.cubix.hr.norbi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record EmployeeDto(
         long id,
        @NotBlank
         String name,
        @NotBlank
         String position,
        @Positive
         int salary,
        @Past
         LocalDateTime employmentStartDate,

         CompanyDto company


) {

}
