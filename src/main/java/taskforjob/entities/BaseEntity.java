package taskforjob.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
public class BaseEntity {
    @Id
    @UuidGenerator
    private String id;
    @Column(name = "visible")
    private Boolean visible = Boolean.TRUE;
    @CreationTimestamp
    @Column(name = "created_date")
    private LocalDateTime createdDate;
}
