package taskforjob.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import taskforjob.enums.GeneralStatus;
import taskforjob.enums.ProfileRole;

@Getter
@Setter
@Table(name = "profile")
@Entity
public class ProfileEntity extends BaseEntity {
    private String name;
    private String userName;
    private String phone;
    private String password;
    private String position;
    @Enumerated(EnumType.STRING)
    private GeneralStatus status;
    @Enumerated(EnumType.STRING)
    private ProfileRole role;

}
