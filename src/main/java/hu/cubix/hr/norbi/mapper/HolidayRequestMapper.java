package hu.cubix.hr.norbi.mapper;

import hu.cubix.hr.norbi.dto.HolidayRequestDto;
import hu.cubix.hr.norbi.model.HolidayRequest;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HolidayRequestMapper {

    @Mapping(source = "employee.id", target = "employeeId")
    @Mapping(source = "manager.id", target = "managerId")
    HolidayRequestDto toDto(HolidayRequest holidayRequest);
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "manager", ignore = true)
    HolidayRequest toEntity(HolidayRequestDto holidayRequestDto);

    List<HolidayRequest> toEntities(List<HolidayRequestDto> holidayRequestDtos);
    List<HolidayRequestDto> toDtos(List<HolidayRequest> holidayRequests);




}
