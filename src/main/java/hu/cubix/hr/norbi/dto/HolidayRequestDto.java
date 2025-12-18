package hu.cubix.hr.norbi.dto;

import java.time.LocalDateTime;

public record HolidayRequestDto(
        Long id,
        Long employeeId,
        Long managerId,
        LocalDateTime startDate,
        LocalDateTime endDate,
        LocalDateTime requestedDate,
        LocalDateTime approvedDate,
        String status

) {
}
