package taskforjob.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskforjob.dto.ProfileResponse;
import taskforjob.entities.ProfileEntity;
import taskforjob.exceptions.APIException;
import taskforjob.repository.ProfileRepository;

import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class ProfileService {
   private final ProfileRepository repository;

   public ProfileEntity getProfileById(String profileId) {
      return repository.findByIdAndVisibleTrue(profileId).orElseThrow(() -> new APIException("profile not found"));
   }

   public String deleteProfile(String profileId) {
       return repository.deleteProfile(profileId) == 1 ? "Success" : "Fail";
   }

   public Function<ProfileEntity, ProfileResponse> mapToResponse() {
       return  profile -> new ProfileResponse(
               profile.getId(),
               profile.getUserName(),
               profile.getPhone(),
               profile.getPhone()
       );
   }
}
