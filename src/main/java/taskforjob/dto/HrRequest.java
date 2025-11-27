package taskforjob.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * @author Abduhoshim
 * @since 23/11/2025
 */
public record HrRequest(
        @NotNull
        @Size(min = 3, max = 15, message = "name not available")
        String name,
        @NotNull
        @Size(min = 3, max = 15, message = "position not available")
        String position
) {
}
