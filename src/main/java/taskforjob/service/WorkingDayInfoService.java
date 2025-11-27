package taskforjob.service;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import taskforjob.dto.ArrivalAndExitTimeRequest;
import taskforjob.dto.WorkingDayInfoResponse;
import taskforjob.entities.WorkingDayInfoEntity;
import taskforjob.exceptions.APIException;
import taskforjob.mapper.WorkingDayInfoMapperI;
import taskforjob.repository.WorkingDayInfoRepository;
import taskforjob.repository.customRepos.WorkingDayInfoCustomRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class WorkingDayInfoService {

    private final WorkingDayInfoRepository  workingDayInfoRepository;
    private final ProfileService profileService;
    private final WorkingDayInfoCustomRepository workingDayInfoCustomRepository;

    public String arrivalTime(ArrivalAndExitTimeRequest arrivalAndExitTimeRequest) {
        WorkingDayInfoEntity entity = new WorkingDayInfoEntity();
        entity.setArrivalTime(LocalDateTime.parse(arrivalAndExitTimeRequest.arrivalTime()));
        entity.setInfo(arrivalAndExitTimeRequest.info());
        entity.setProfileId(arrivalAndExitTimeRequest.profileId());
        workingDayInfoRepository.save(entity);
        return entity.getId();
    }

    public String exitTime(ArrivalAndExitTimeRequest arrivalAndExitTimeRequest,String workingDayInfoId) {
        WorkingDayInfoEntity entity = getWorkingDayInfoEntity(workingDayInfoId);
        entity.setExitTime(LocalDateTime.parse(arrivalAndExitTimeRequest.exitTime()));
//        entity.setProfileId(arrivalAndExitTimeRequest.profileId());
        entity.setInfo(arrivalAndExitTimeRequest.info());
        workingDayInfoRepository.save(entity);
        return entity.getId();
    }

    public WorkingDayInfoEntity getWorkingDayInfoEntity(String workingDayInfoId) {
        return workingDayInfoRepository.findById(workingDayInfoId).orElseThrow(() -> new APIException("Working Day Info Not Found"));
    }

    public WorkingDayInfoResponse getById(String workingDayInfoId) {
        return mapToResponse().apply(getWorkingDayInfoEntity(workingDayInfoId));
    }

    private Function<WorkingDayInfoEntity, WorkingDayInfoResponse> mapToResponse() {
        return entity -> new WorkingDayInfoResponse(
                entity.getArrivalTime(),
                entity.getExitTime(),
                entity.getDelayTime(),
                profileService.mapToResponse().apply(profileService.getProfileById(entity.getProfileId()))
        );
    }


    public PageImpl<@NotNull WorkingDayInfoMapperI> getMonthlyOrWeeklyInfo(int mont, int page, int size) {
        PageRequest pageRequest = PageRequest.of(page-1, size);
        Page<@NotNull WorkingDayInfoMapperI> allByDate = workingDayInfoRepository.getAllByDate(pageRequest, mont);
        return new PageImpl<>(allByDate.getContent(), pageRequest, allByDate.getTotalElements());
    }
}
