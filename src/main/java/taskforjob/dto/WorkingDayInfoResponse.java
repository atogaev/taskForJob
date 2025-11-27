package taskforjob.dto;

import java.sql.Time;
import java.time.LocalDateTime;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
public record WorkingDayInfoResponse(
        LocalDateTime arrivalTime,
        LocalDateTime exitTime,
        Time delayTime,
        ProfileResponse profileResponse
) {
}
