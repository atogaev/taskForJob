package taskforjob.repository.customRepos;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import taskforjob.dto.FilterResultDTO;
import taskforjob.dto.WorkingDayInfoFilterResponse;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Abduhoshim
 * @since 27/11/2025
 */
@Repository
@RequiredArgsConstructor
public class WorkingDayInfoCustomRepository {

    private final EntityManager em;

//    public FilterResultDTO<WorkingDayInfoFilterResponse> getWorkingDayInfoFilter(LocalDate localDate, PageRequest pageRequest) {
//        StringBuilder sql = new StringBuilder();
//        Map<String,Object> params = new HashMap<>();
//        sql.append(" WHERE w.visible = true ");
//
//        if (localDate != null && localDate.isBefore(LocalDate.now())) {
//            sql.append(" AND w.created_date = :localDate ");
//        }
//    }


}
