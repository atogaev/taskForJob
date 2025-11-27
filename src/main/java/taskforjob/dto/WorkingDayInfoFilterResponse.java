package taskforjob.dto;

import java.sql.Time;
import java.time.Duration;

/**
 * @author Abduhoshim
 * @since 27/11/2025
 */
public record WorkingDayInfoFilterResponse(
        String name,
        String phone,
        String position,
        Duration totalDelayTime

) {
}
