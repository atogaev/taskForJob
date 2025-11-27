package taskforjob.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import taskforjob.config.CustomDetails;
import taskforjob.entities.ProfileEntity;
import taskforjob.enums.ProfileRole;

import java.util.Objects;

public class SpringSecurityUtil {

    private static CustomDetails getCurrentUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return (CustomDetails) authentication.getPrincipal();
    }

    public static ProfileEntity getCurrentEntity() {
        return getCurrentUserDetails().getProfile();
    }

    public static String getCurrentUserId() {
        return getCurrentEntity().getId();
    }

    public static boolean containsRole(ProfileRole requiredRole) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        CustomDetails user = (CustomDetails) authentication.getPrincipal();
        assert user != null;
        return user.getAuthorities().stream().anyMatch(grantedAuthority -> Objects.equals(grantedAuthority.getAuthority(), requiredRole.name()));
    }
}
