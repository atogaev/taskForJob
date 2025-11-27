package taskforjob.dto;

import taskforjob.enums.ProfileRole;

public record AuthorizationResponse(
        String id,
        String name,
        ProfileRole roles,
        String accessToken,
        String phone
) {
}
