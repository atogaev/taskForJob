package taskforjob.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taskforjob.dto.VacationRequestByManager;
import taskforjob.dto.VacationRequestByWorker;
import taskforjob.dto.VacationResponse;
import taskforjob.service.VacationService;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@RestController
@RequestMapping(path = "/api/v1/vacation")
@RequiredArgsConstructor
public class VacationController {

    private final VacationService vacationService;

    @PostMapping(path = "")
    @PreAuthorize("hasAnyRole('ROLE_HR','ROLE_WORKER')")
    public ResponseEntity<@NotNull String> createVacation(@RequestBody @Valid VacationRequestByWorker vacationRequestByWorker){
        return ResponseEntity.ok(vacationService.create(vacationRequestByWorker));
    }

    @PutMapping(path = "/update/{vacationId}")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull String> updateVacation(@RequestBody VacationRequestByManager vacationRequestByManager,
                                                          @PathVariable("vacationId") String vacationId){
        return ResponseEntity.ok(vacationService.updateVacation(vacationRequestByManager,vacationId));
    }

    @GetMapping(path = "/{vacationId}")
    @PreAuthorize("hasAnyRole('ROLE_HR','ROLE_WORKER')")
    public ResponseEntity<@NotNull VacationResponse> getVacation(@PathVariable("vacationId") String vacationId){
        return ResponseEntity.ok(vacationService.findById(vacationId));
    }




}
