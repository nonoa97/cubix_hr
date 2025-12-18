package hu.cubix.hr.norbi.service;
import hu.cubix.hr.norbi.model.Employee_;
import hu.cubix.hr.norbi.model.HolidayRequest;

import hu.cubix.hr.norbi.model.HolidayRequest_;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class HolidayRequestSpecification {

    public static Specification<HolidayRequest> noFilter() {
        return (root, query, cb) -> cb.conjunction();
    }

public static Specification<HolidayRequest> hasStatus(String status) {
    return (root, query,cb) -> cb.equal(root.get(HolidayRequest_.status.getName()), status.toUpperCase());

}

public static Specification<HolidayRequest> employeeNameStartsWidth(String prefix) {
    return (root, q, cb) -> cb.like(cb.lower(root.get(HolidayRequest_.employee).get(Employee_.name)), prefix.toLowerCase() + "%");

}

    public static Specification<HolidayRequest> managerNameStartsWidth(String prefix) {
        return (root, q, cb) -> cb.like(cb.lower(root.get(HolidayRequest_.manager).get(Employee_.name)), prefix.toLowerCase() + "%");

    }

    public static Specification<HolidayRequest>  creationDateBetween(LocalDateTime from, LocalDateTime until) {

        return (root, query, cb) -> cb.between(root.get(HolidayRequest_.requestedDate), from, until);
    }

    public static Specification<HolidayRequest> holidayTimeIntersect(LocalDateTime from, LocalDateTime until) {
        return (root, query, cb) -> cb.and(
                cb.lessThanOrEqualTo(root.get(HolidayRequest_.startDate), until),
                cb.greaterThanOrEqualTo(root.get(HolidayRequest_.endDate), from)
        );
    }




}
