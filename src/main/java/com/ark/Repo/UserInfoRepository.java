package com.ark.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ark.model.UserInfo;

@Repository

public interface UserInfoRepository extends JpaRepository<UserInfo, Long>{

	
	@Query("SELECT u FROM UserInfo u WHERE u.email = :email")
	Optional<UserInfo> findByEmail(@Param("email") String email);
	
	@Query("SELECT u FROM UserInfo u WHERE u.role = :role")
	List<UserInfo> findByRole(@Param("role") String role);


}

