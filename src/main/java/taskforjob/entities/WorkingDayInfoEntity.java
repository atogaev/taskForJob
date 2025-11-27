package taskforjob.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Time;
import java.time.LocalDateTime;

/**
 * @author Abduhoshim
 * @since 26/11/2025
 */
@Entity
@Table(name = "working_day_info")
@Getter
@Setter
public class WorkingDayInfoEntity extends BaseEntity{

    private LocalDateTime arrivalTime;
    private LocalDateTime exitTime;
    private String info;
    private Time delayTime;
    private Time EarlyExitTime;

    @Column(name = "profile_id")
    private String profileId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id",insertable = false,updatable = false)
    private ProfileEntity profile;
}
