package taskforjob.service;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import taskforjob.dto.HrRequest;
import taskforjob.dto.HrResponse;
import taskforjob.entities.ProfileEntity;
import taskforjob.repository.ProfileRepository;
import taskforjob.repository.customRepos.CustomHrRepository;

import java.util.function.Function;

/**
 * @author Abduhoshim
 * @since 23/11/2025
 */
@Service
@RequiredArgsConstructor
public class HrService {

    private final ProfileRepository profileRepository;
    private final ProfileService profileService;
    private final CustomHrRepository customHrRepository;

    public String create(HrRequest hrRequest) {
        ProfileEntity entity = new ProfileEntity();
        entity.setName(hrRequest.name());
        entity.setPosition(hrRequest.position());
        profileRepository.save(entity);
        return entity.getId();
    }

    public HrResponse updateWorker(String workerId, HrRequest hrRequest) {
        ProfileEntity entity = profileService.getProfileById(workerId);
        entity.setName(hrRequest.name());
        entity.setPosition(hrRequest.position());
        profileRepository.save(entity);
        return mapHrEntityToHrResponse().apply(entity);
    }

    public String delete(String workerId) {
        return profileService.deleteProfile(workerId);
    }

    public HrResponse getWorker(String workerId) {
        return mapHrEntityToHrResponse().apply(profileService.getProfileById(workerId));
    }

    private Function<ProfileEntity, HrResponse> mapHrEntityToHrResponse() {
        return hrEntity -> new HrResponse(
                hrEntity.getId(),
                hrEntity.getName(),
                hrEntity.getCreatedDate(),
                hrEntity.getPosition()
        );
    }

    public PageImpl<@NotNull HrResponse> getWorkers(HrRequest hrRequest, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page - 1, size);
        var filter = customHrRepository.getWorkers(hrRequest, pageRequest.getPageNumber(), pageRequest.getPageSize());
        return new PageImpl<>(filter.getList(), pageRequest, filter.getTotalCount());
    }
}
