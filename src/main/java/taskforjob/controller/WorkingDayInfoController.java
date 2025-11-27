package taskforjob.controller;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taskforjob.dto.ArrivalAndExitTimeRequest;
import taskforjob.dto.WorkingDayInfoResponse;
import taskforjob.mapper.WorkingDayInfoMapperI;
import taskforjob.service.WorkingDayInfoService;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@RestController
@RequestMapping(path = "/api/v1/working_day_info")
@RequiredArgsConstructor
public class WorkingDayInfoController {

    private final WorkingDayInfoService workingDayInfoService;

    @PostMapping(path = "/create")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull String> arrivalTime(@RequestBody ArrivalAndExitTimeRequest arrivalAndExitTimeRequest) {
        return ResponseEntity.ok(workingDayInfoService.arrivalTime(arrivalAndExitTimeRequest));
    }

    @PutMapping(path = "/update/{workingDayInfoId}")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull String> departureTime(@PathVariable("workingDayInfoId") String workingDayInfoId,
                                                         @RequestBody ArrivalAndExitTimeRequest arrivalAndExitTimeRequest) {
        return ResponseEntity.ok(workingDayInfoService.exitTime(arrivalAndExitTimeRequest, workingDayInfoId));
    }

    @GetMapping(path = "/geyById/{workingDayInfoId}")
    @PreAuthorize("hasAnyRole('ROLE_HR','ROLE_WORKER')")
    public ResponseEntity<@NotNull WorkingDayInfoResponse> getGeyById(@PathVariable("workingDayInfoId") String workingDayInfoId) {
        return ResponseEntity.ok(workingDayInfoService.getById(workingDayInfoId));
    }

    @GetMapping(path = "getInfo")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull PageImpl<@NotNull WorkingDayInfoMapperI>> getMonthly(@RequestParam("month") int month,
                                                                                        @RequestParam(value = "page",defaultValue = "1")int page,
                                                                                        @RequestParam(value = "size",defaultValue = "10")int size){
        return ResponseEntity.ok(workingDayInfoService.getMonthlyOrWeeklyInfo(month, page, size));
    }
}
