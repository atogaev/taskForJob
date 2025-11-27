package taskforjob.dto;

import taskforjob.enums.VacationStatus;
import taskforjob.enums.VacationType;

import java.time.LocalDate;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
public record VacationResponse(
        String vacationId,
        String info,
        VacationStatus vacationStatus,
        VacationType vacationType,
        LocalDate startDate,
        LocalDate endDate,
        ProfileResponse profileResponse
) {
}
