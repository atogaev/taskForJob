package taskforjob.dto;

import java.time.LocalDateTime;

/**
 * @author Abduhoshim
 * @since 23/11/2025
 */

public record HrResponse(
        String workerId,
        String name,
        LocalDateTime created,
        String position
) {
}
