package taskforjob.dto;

import jakarta.validation.constraints.NotNull;
import taskforjob.enums.VacationType;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
public record VacationRequestByWorker(
        @NotNull
        VacationType vacationType,
        @NotNull
        String info
) {
}
