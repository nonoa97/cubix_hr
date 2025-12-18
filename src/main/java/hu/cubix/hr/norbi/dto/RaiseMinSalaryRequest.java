package hu.cubix.hr.norbi.dto;

public record RaiseMinSalaryRequest(
        long companyId,
        String jobName,
        int newMinSalary
) {
}
