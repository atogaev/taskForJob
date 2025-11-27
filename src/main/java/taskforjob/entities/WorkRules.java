package taskforjob.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;
import java.sql.Timestamp;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@Entity
@Table(name = "work_rules")
@Getter
@Setter
public class WorkRules extends BaseEntity {

    @Column(name = "work_start_time")
    private Time workingStartTime;
    @Column(name = "work_end_time")
    private Time workingEndTime;
}
