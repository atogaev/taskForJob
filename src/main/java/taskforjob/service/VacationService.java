package taskforjob.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import taskforjob.dto.VacationRequestByManager;
import taskforjob.dto.VacationRequestByWorker;
import taskforjob.dto.VacationResponse;
import taskforjob.entities.VacationEntity;
import taskforjob.enums.VacationStatus;
import taskforjob.exceptions.APIException;
import taskforjob.repository.VacationRepository;

import java.util.function.Function;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@Service
@RequiredArgsConstructor
public class VacationService {

    private final VacationRepository vacationRepository;
    private final ProfileService profileService;

    public String create(VacationRequestByWorker vacationRequestByWorker) {
        VacationEntity entity = new VacationEntity();
        entity.setInfo(vacationRequestByWorker.info());
        entity.setType(vacationRequestByWorker.vacationType());
        entity.setStatus(VacationStatus.IN_PROCESS);
        vacationRepository.save(entity);
        return entity.getId();
    }

    public VacationResponse findById(String vacationId) {
        return mapToResponse().apply(getVacationById(vacationId));
    }

    public VacationEntity getVacationById(String vacationId){
        return vacationRepository.findById(vacationId).orElseThrow(()-> new APIException("Vacation not found"));
    }

    public String updateVacation(VacationRequestByManager vacationRequestByManager,String vacationId) {
        VacationEntity entity = getVacationById(vacationId);
        entity.setStartDate(vacationRequestByManager.startDate());
        entity.setEndDate(vacationRequestByManager.endDate());
        entity.setStatus(vacationRequestByManager.vacationStatus());
        entity.setType(vacationRequestByManager.vacationType());
        vacationRepository.save(entity);
        return entity.getId();
    }

    private Function<VacationEntity,VacationResponse> mapToResponse(){
        return vacationEntity -> new VacationResponse(
                vacationEntity.getId(),
                vacationEntity.getInfo(),
                vacationEntity.getStatus(),
                vacationEntity.getType(),
                vacationEntity.getStartDate(),
                vacationEntity.getEndDate(),
                profileService.mapToResponse().apply(profileService.getProfileById(vacationEntity.getProfileId()))
        );
    }

}
