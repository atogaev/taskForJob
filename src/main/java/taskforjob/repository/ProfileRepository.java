package taskforjob.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import taskforjob.entities.ProfileEntity;

import java.util.List;
import java.util.Optional;
@Repository
public interface ProfileRepository extends CrudRepository<ProfileEntity, String> {
    Optional<ProfileEntity> findByUserNameAndVisibleIsTrue(String phone);

    Optional<ProfileEntity> findByUserNameAndVisible(String phone, Boolean visible);


    Optional<ProfileEntity> findByIdAndVisible(String id, Boolean visible);

    Optional<ProfileEntity> findByUserNameAndPasswordAndVisible(String phone, String pswd, Boolean visible);

    List<ProfileEntity> findAllByVisible(Boolean visible);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity p set p.status = ?1 where  p.id = ?2")
//    Integer update(GeneralStatus status, String id);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity  p set p.photoId = ?1 where p.id = ?2")
//    Integer updatePhoto(String photoId, String profileId);
//
//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity  p set p.visible = ?1, p.deletedDate = ?2, p.deletedId = ?3 where  p.id = ?4")
//    Integer delete(Boolean visible, LocalDateTime deletedDate, String deletedId, String profileId);
//
//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity  p set p.visible = ?1, p.deletedDate = ?2 where  p.id = ?3")
//    Integer deleteNotActiveUser(Boolean visible, LocalDateTime deletedDate, String profileId);
//
//    @Modifying
//    @Transactional
//    @Query("update ProfileEntity set status = ?2 where  id = ?1")
//    void updateStatus(String id, GeneralStatus active);
//
//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity set password =:newPassword where id =:id")
//    int updatePassword(@Param("id") String id, @Param("newPassword") String nPswd);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity set tempPhone = :newPhone  where id=:id")
//    void changeNewPhone(@Param("id") String id,
//                        @Param("newPhone") String newPhone);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity set userName = :userName where id=:id")
//    int changePhone(@Param("id") String id,
//                    @Param("phone") String userName);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity as p set p.name =:name,p.surname =:surname where p.id =:id")
//    int updateDeteil(String name, String surname, String id);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity as p set p.password =:newPassword where p.id =:id and p.password =:oldPassword")
//    int updatePassword(String newPassword, String oldPassword, String id);
//
//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity set visible = false where id = ?1")
//    void deleteAccount(String id);

//    @Transactional
//    @Modifying
//    @Query("update ProfileEntity  set status = 'NOT_ACTIVE' where id = ?1")
//    int iAmDelete(String profileId);

    @Transactional
    @Modifying
    @Query("update ProfileEntity set visible = false where id = ?1")
    int deleteProfile(String id);

    Optional<ProfileEntity> findByIdAndVisibleTrue(String profileId);

    Optional<ProfileEntity> findByPhoneAndVisible(String phone, boolean b);
}

