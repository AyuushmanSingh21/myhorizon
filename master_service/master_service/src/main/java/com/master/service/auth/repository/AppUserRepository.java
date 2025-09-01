package com.master.service.auth.repository;

import com.master.service.auth.model.AppUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;

import java.util.List;


@Repository
public interface AppUserRepository extends JpaRepository<AppUserEntity, Integer>{
	
	@Query("from AppUserEntity au where au.emailId =?1 and au.firstName = ?2 and au.middleName = ?3 and au.lastName = ?4")
	public AppUserEntity getAppUserByEmailFirstMiddleandLastName(String emailId, String firstName, String middleName, String lastName);
	
	@Query("from AppUserEntity au where au.userId =?1 and au.userStatus = 'N' ")
	public AppUserEntity getAppUserById(int userId);

	@Query("from AppUserEntity au where au.userId =?1 and au.userStatus =?2")
	public AppUserEntity getAppUserByIdAndStatus(int userId, char c);

	@Query(value = "select * from app_user_dim where email_id = ?1", nativeQuery = true)
	Optional<AppUserEntity> getAppUserByEmail(String emailId);

	@Query(value = "select * from app_user_dim where user_status = 'N'", nativeQuery = true)
	public List<AppUserEntity> findAllAppUser();

}
