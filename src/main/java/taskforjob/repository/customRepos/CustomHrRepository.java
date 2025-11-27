package taskforjob.repository.customRepos;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import taskforjob.dto.FilterResultDTO;
import taskforjob.dto.HrRequest;
import taskforjob.dto.HrResponse;
import taskforjob.utils.MapperUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Abduhoshim
 * @since 24/11/2025
 */
@Repository
@AllArgsConstructor
public class CustomHrRepository {
    private EntityManager em;

    public FilterResultDTO<HrResponse> getWorkers(HrRequest hrRequest, int page, int size) {

        StringBuilder builder = new StringBuilder();
        Map<String, Object> params = new HashMap<>();
        builder.append(" where p.visible is true ");

        if (hrRequest.name() != null && !hrRequest.name().isEmpty()) {
            builder.append(" and lower(p.name) like :name ");
            params.put("name", "%" + hrRequest.name().toLowerCase() + "%");
        }
        if (hrRequest.position() != null && !hrRequest.position().isEmpty()) {
            builder.append(" and lower(p.position) like :position ");
            params.put("position", "%" + hrRequest.position().toLowerCase() + "%");
        }

        String sql = "SELECT " +
                " p.id, " +
                " p.name, " +
                " p.created_date ," +
                " p.position " +
                "FROM profile AS p " +
                builder;
        String countSql = "SELECT COUNT(*) FROM profile AS p" + builder;

        Query query = em.createNativeQuery(sql);
        Query queryCount = em.createNativeQuery(countSql);

        for (Map.Entry<String, Object> param : params.entrySet()) {
            query.setParameter(param.getKey(), param.getValue());
            queryCount.setParameter(param.getKey(), param.getValue());
        }

        List<Object[]> list = query.getResultList();
        Long count = (Long) queryCount.getSingleResult();

        List<HrResponse> hrResponses = new ArrayList<>();
        for (Object[] obj : list) {
            HrResponse hrResponse = new HrResponse(
                    MapperUtil.getStringValue(obj[0]),
                    MapperUtil.getStringValue(obj[1]),
                    MapperUtil.getLocalDateValue(obj[2]),
                    MapperUtil.getStringValue(obj[3])
            );
            hrResponses.add(hrResponse);
        }
        return new FilterResultDTO<>(hrResponses, count);
    }
}
