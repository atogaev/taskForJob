package taskforjob.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import taskforjob.enums.VacationStatus;
import taskforjob.enums.VacationType;

import java.time.LocalDate;

/**
 * @author Abduhoshim
 * @since 25/11/2025
 */
@Entity
@Table(name = "vacation")
@Getter
@Setter
@DynamicInsert
@DynamicUpdate
public class VacationEntity extends BaseEntity {

    @Column(columnDefinition = "text")
    private String info;

    @Column(name = "vacation_status")
    @Enumerated(EnumType.STRING)
    private VacationStatus status;

    @Column(name = "vacation_type")
    @Enumerated(EnumType.STRING)
    private VacationType type;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "profile_id")
    private String profileId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id",updatable = false,insertable = false)
    private ProfileEntity profile;




}
