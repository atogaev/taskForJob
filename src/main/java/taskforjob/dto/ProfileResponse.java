package taskforjob.dto;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
public record ProfileResponse(
        String profileId,
        String name,
        String phone,
        String position
) {
}
