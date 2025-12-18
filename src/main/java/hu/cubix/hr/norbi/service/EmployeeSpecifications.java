package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.model.*;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class EmployeeSpecifications {

    public static Specification<Employee> noFilter() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.conjunction();
    }

    public static Specification<Employee> hasId( Long id) {
        return (root, q, cb) -> cb.equal(root.get(Employee_.id), id);

    }

    public static Specification<Employee> nameStartsWidth( String prefix) {
        return (root, q, cb) -> cb.like(cb.lower(root.get(Employee_.name)), prefix.toLowerCase() + "%");
    }

    public static Specification<Employee> hasPositionName( String positionName) {
        return (root, cq, cb  )-> cb.equal(root.get(Employee_.position).get(Position_.name), positionName);
    }

    public static Specification<Employee> salaryWithinFivePercent(int salary) {
        return (root, cq, cb) -> {
            int min = (int) Math.floor(salary * 0.95);
            int max = (int) Math.ceil(salary * 1.05);
            return cb.between(root.get(Employee_.salary), min, max);
        };
    }

    public static Specification<Employee> hasEmploymentDate(LocalDateTime dateTime) {
        LocalDate date = dateTime.toLocalDate();

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        return (root, query, cb) -> cb.between(root.get(Employee_.employmentStartDate), start, end);
    }

   public static Specification<Employee> companyNameStartsWidth(String prefix) {
        return (root, cq, cb) ->
                cb.like(cb.lower(root.get(Employee_.company).get(Company_.name)), prefix.toLowerCase() + "%");
   }




}
