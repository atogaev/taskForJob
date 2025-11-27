package taskforjob.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ArrivalAndExitTimeRequest(
        String arrivalTime,
        String exitTime,
        String info,
        String profileId
) {
}
