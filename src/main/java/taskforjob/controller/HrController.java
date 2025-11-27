package taskforjob.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import taskforjob.dto.HrRequest;
import taskforjob.dto.HrResponse;
import taskforjob.service.HrService;

/**
 * @author Abduhoshim
 * @since 23/11/2025
 */
@RestController
@RequestMapping(path = "api/v1/hr")
@RequiredArgsConstructor
public class HrController {

    private final HrService hrService;

    @PostMapping(path = "/create")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull String> createWorker(@RequestBody @Valid HrRequest hrRequest) {
        return ResponseEntity.ok(hrService.create(hrRequest));
    }

    @GetMapping(path = "/{workerId}")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull HrResponse> getWorker(@PathVariable("workerId") String workerId) {
        return ResponseEntity.ok(hrService.getWorker(workerId));
    }

    @PutMapping(path = "/update-worker/{workerId}")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull HrResponse> updateWorker(@PathVariable("workerId") String workerId,
                                                            @RequestBody @Valid HrRequest hrRequest) {
        return ResponseEntity.ok(hrService.updateWorker(workerId, hrRequest));
    }

    @DeleteMapping(path = "/delete_worker/{workerId}")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull String> deleteWorker(@PathVariable("workerId") String workerId) {
        return ResponseEntity.ok(hrService.delete(workerId));
    }

    @PostMapping(path = "/filter")
    @PreAuthorize("hasRole('ROLE_HR')")
    public ResponseEntity<@NotNull PageImpl<@NotNull HrResponse>> filterWorker(@RequestBody HrRequest hrRequest,
                                                                               @RequestParam(value = "page", defaultValue = "1") int page,
                                                                               @RequestParam(value = "size", defaultValue = "10") int size) {
        return ResponseEntity.ok(hrService.getWorkers(hrRequest, page, size));
    }

}
