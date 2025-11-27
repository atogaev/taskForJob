package taskforjob.repository;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import taskforjob.entities.VacationEntity;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@Repository
public interface VacationRepository extends CrudRepository<@NotNull VacationEntity, @NotNull String> {
}
