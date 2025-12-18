package hu.cubix.hr.norbi.service;

import hu.cubix.hr.norbi.dto.HolidayRequestExampleDto;
import hu.cubix.hr.norbi.model.Employee;
import hu.cubix.hr.norbi.model.HolidayRequest;
import hu.cubix.hr.norbi.model.HolidayStatus;
import hu.cubix.hr.norbi.repository.HolidayRequestRepository;
import hu.cubix.hr.norbi.security.HrUser;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static hu.cubix.hr.norbi.service.HolidayRequestSpecification.*;


@Service
public class HolidayRequestService {

    @Autowired
    private HolidayRequestRepository holidayRequestRepository;
    @Autowired
    private EmployeeService employeeService;


    @Transactional
    public HolidayRequest create(HolidayRequest holidayRequest) {

        long employeeId = getAuthenticatedUser().getEmployee().getId();

        Employee employee = employeeService.getEmployee(employeeId);
        holidayRequest.setEmployee(employee);
        holidayRequest.setRequestedDate(LocalDateTime.now());
        holidayRequest.setStatus(HolidayStatus.PENDING);
        return holidayRequestRepository.save(holidayRequest);
    }

    public List<HolidayRequest> findAll() {
        return holidayRequestRepository.findAll();
    }

    public Optional<HolidayRequest> findHolidayRequest(long id) {
        return holidayRequestRepository.findById(id);
    }

    @Transactional
    public HolidayRequest update(HolidayRequest holidayRequest, long id) {
        HolidayRequest original = findHolidayRequest(id).get();

        if(original.getEmployee().getId() != getAuthenticatedUser().getEmployee().getId()){
            throw new AccessDeniedException("You are not authorized to update holiday requests of other employees");
        }

        if (!HolidayStatus.PENDING.equals(original.getStatus())){

            throw new  AccessDeniedException("Holiday request has already been processed");
        }

        original.setEndDate(holidayRequest.getEndDate());
        original.setStartDate(holidayRequest.getStartDate());
        return original;


    }

    @Transactional
    public void delete(long id) {
        HolidayRequest original = findHolidayRequest(id).get();

        if(original.getEmployee().getId() != getAuthenticatedUser().getEmployee().getId()){
            throw new AccessDeniedException("You are not authorized to delete holiday requests of other employees");
        }


        if (!HolidayStatus.PENDING.equals(original.getStatus())) {

            throw new  AccessDeniedException("Holiday request has already been processed");
        }
        holidayRequestRepository.deleteById(id);

    }

    @Transactional
    public HolidayRequest handleRequestStatus(long id,  boolean status) {

        HolidayRequest holidayRequest = findHolidayRequest(id).get();
        Employee manager = getAuthenticatedUser().getEmployee();
        long managerId = manager.getId();

        if(managerId != holidayRequest.getEmployee().getManager().getId()){
            throw new AccessDeniedException("You are not authorized to this handle holiday request");
        }
        holidayRequest.setApprovedDate(LocalDateTime.now());
        holidayRequest.setManager(manager);

            if(status){
                holidayRequest.setStatus(HolidayStatus.APPROVED);
            }else {
                holidayRequest.setStatus(HolidayStatus.REJECTED);

        }
        return holidayRequest;

    }

    public Page<HolidayRequest> findByExample(HolidayRequestExampleDto dto, Pageable pageable) {
        String employeeName = dto.employeeName();
        String managerName = dto.managerName();
        String status = dto.status();
        LocalDateTime createdFrom = dto.createdFrom();
        LocalDateTime createdUntil = dto.createdUntil();
        LocalDateTime holidayStartDate = dto.holidayStartDate();
        LocalDateTime holidayEndDate = dto.holidayEndDate();

        Specification<HolidayRequest> spec = noFilter();

        if(StringUtils.hasLength(employeeName)) {
            spec = spec.and(employeeNameStartsWidth(employeeName));
        }
        if(StringUtils.hasLength(managerName)) {
            spec = spec.and(managerNameStartsWidth(managerName));
        }
        if(StringUtils.hasLength(status)) {
            spec = spec.and(hasStatus(status));
        }
        if(holidayStartDate != null && holidayEndDate != null) {
            spec = spec.and(holidayTimeIntersect(holidayStartDate, holidayEndDate));
        }
        if(createdFrom != null && createdUntil != null) {
            spec = spec.and(creationDateBetween(createdFrom, createdUntil));
        }
        return holidayRequestRepository.findAll(spec, pageable);

    }

    private HrUser getAuthenticatedUser() {
        return (HrUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }





}
