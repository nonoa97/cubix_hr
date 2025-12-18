package hu.cubix.hr.norbi.dto;

import java.time.LocalDateTime;

public record HolidayRequestExampleDto(
        String status,
        String employeeName,
        String managerName,
        LocalDateTime createdFrom,
        LocalDateTime createdUntil,
        LocalDateTime holidayStartDate,
        LocalDateTime holidayEndDate
) {
}
