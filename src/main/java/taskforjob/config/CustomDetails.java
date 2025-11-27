package taskforjob.config;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import taskforjob.entities.ProfileEntity;
import taskforjob.enums.ProfileRole;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

@Getter
public class CustomDetails implements UserDetails {
    private final ProfileEntity profile;
    private final List<SimpleGrantedAuthority> roleList = new LinkedList<>();

    public CustomDetails(ProfileEntity profile, ProfileRole role) {
        this.profile = profile;
        this.roleList.add(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public @NotNull Collection<? extends GrantedAuthority> getAuthorities() {
        return roleList;
    }

    @Override
    public String getPassword() {
        return profile.getPassword();
    }

    @Override
    public @NotNull String getUsername() {
        return profile.getPhone();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }


}
