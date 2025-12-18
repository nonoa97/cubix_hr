package hu.cubix.hr.norbi.controller;

import hu.cubix.hr.norbi.dto.HolidayRequestDto;
import hu.cubix.hr.norbi.dto.HolidayRequestExampleDto;
import hu.cubix.hr.norbi.mapper.HolidayRequestMapper;
import hu.cubix.hr.norbi.model.HolidayRequest;
import hu.cubix.hr.norbi.service.HolidayRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.SortDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/holiday")
public class HolidayRequestController {

    @Autowired
    private HolidayRequestService holidayRequestService;
    @Autowired
    private HolidayRequestMapper holidayRequestMapper;

    @GetMapping
    public List<HolidayRequestDto> findAll() {
        return holidayRequestMapper.toDtos(holidayRequestService.findAll());
    }

    @GetMapping("/{id}")
    public HolidayRequestDto findById(@PathVariable long id) {
        return holidayRequestMapper.toDto(holidayRequestService.findHolidayRequest(id).get());
    }



    @PostMapping
    public HolidayRequestDto createHolidayRequest(@RequestBody HolidayRequestDto request) {

        HolidayRequest holidayRequest = holidayRequestMapper.toEntity(request);
       return holidayRequestMapper.toDto(holidayRequestService.create(holidayRequest));

    }

    @PutMapping("/{requestId}")
    public HolidayRequestDto updateHolidayRequest(@RequestBody HolidayRequestDto request, @PathVariable long requestId) {
        HolidayRequest holidayRequest = holidayRequestMapper.toEntity(request);
        return holidayRequestMapper.toDto(holidayRequestService.update(holidayRequest, requestId));
    }

    @DeleteMapping("/{requestId}")
    public void deleteHolidayRequest(@PathVariable long requestId) {
            holidayRequestService.delete(requestId);


    }

    @PutMapping("/handle/{id}")
    public HolidayRequestDto handleHolidayRequest(
                                                  @PathVariable long id,
                                                  @RequestParam(name = "status", required = true) boolean status){

        return holidayRequestMapper.toDto(holidayRequestService.handleRequestStatus(id,status));

    }

    @PostMapping("/filter")
    public List<HolidayRequestDto> filterHolidayRequest(@RequestBody HolidayRequestExampleDto exampleDto,
                                                        @SortDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable){
        Page<HolidayRequest> page = holidayRequestService.findByExample(exampleDto, pageable);
        return holidayRequestMapper.toDtos(page.getContent());
    }

}
