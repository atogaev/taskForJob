package taskforjob.repository;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import taskforjob.entities.WorkingDayInfoEntity;
import taskforjob.mapper.WorkingDayInfoMapperI;

import java.time.LocalDate;
import java.util.Date;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
public interface WorkingDayInfoRepository extends CrudRepository<@NotNull WorkingDayInfoEntity, @NotNull String> {

    @Query(value = "SELECT " +
            "  p.name AS name, " +
            "    p.phone AS phone , " +
            "    p.position AS position , " +
            "    SUM(delay_time::interval)::text AS totalDelayTime   " +
            "FROM working_day_info AS w " +
            "INNER JOIN profile AS p ON p.id = w.profile_id " +
            "WHERE w.visible = TRUE " +
            "  AND p.visible = TRUE " +
            "  AND ( " +
            "        (:month IS NOT NULL  " +
            "            AND EXTRACT(MONTH FROM w.created_date) =:month " +
            "        ) " +
            "        OR " +
            "        (:month IS NULL  " +
            "            AND w.created_date >= NOW() - INTERVAL '7 days' " +
            "        ) " +
            "      ) " +
            "GROUP BY p.name, p.phone, p.position " +
            "ORDER BY MAX(w.created_date) DESC ",nativeQuery = true,
            countQuery = "SELECT count(*) FROM working_day_info AS w " +
                    "INNER JOIN profile AS p ON p.id = w.profile_id " +
                    "WHERE w.visible = TRUE " +
                    "            AND p.visible = TRUE " +
                    "              AND (  " +
                    "                    (:month IS NOT NULL   " +
                    "                        AND EXTRACT(MONTH FROM w.created_date) =:month  " +
                    "                    )  " +
                    "                    OR  " +
                    "                    (:month IS NULL   " +
                    "                        AND w.created_date >= NOW() - INTERVAL '7 days'  " +
                    "                    )  " +
                    "                  ) ")
    Page<WorkingDayInfoMapperI> getAllByDate(PageRequest pageRequest, @Param("month") int month);
}
