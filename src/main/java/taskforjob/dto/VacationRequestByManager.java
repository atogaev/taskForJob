package taskforjob.dto;

import taskforjob.enums.VacationStatus;
import taskforjob.enums.VacationType;

import java.time.LocalDate;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
public record VacationRequestByManager(
        LocalDate startDate,
        LocalDate endDate,
        VacationStatus vacationStatus,
        VacationType vacationType
) {
}
