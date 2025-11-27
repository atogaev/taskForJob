package taskforjob.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorizationRequest(
        @NotBlank
        String phone,
        @NotBlank
        @Size(min = 6)
        String password
) {
}
