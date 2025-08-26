 package com.ark.Repo;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ark.model.StudentProfile;

//Repository
public interface StudentRepository extends JpaRepository<StudentProfile, Long> {
	
//Optional <StudentProfile> findByUserId(Long userId);


Optional <StudentProfile> findByEmail(String mail);

}

