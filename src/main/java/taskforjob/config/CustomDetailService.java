package taskforjob.config;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import taskforjob.exceptions.APIException;
import taskforjob.repository.ProfileRepository;

@Service
public class CustomDetailService implements UserDetailsService {
    @Autowired
    private ProfileRepository profileRepository;

    @Override
    public @NotNull UserDetails loadUserByUsername(@NotNull String userName) throws UsernameNotFoundException {
        var optionalOfUser = profileRepository.findByPhoneAndVisible(userName, true);
        if (optionalOfUser.isEmpty()) {
            throw new APIException("Profile not found!");
        }
        return new CustomDetails(optionalOfUser.get(),optionalOfUser.get().getRole());
    }
}
