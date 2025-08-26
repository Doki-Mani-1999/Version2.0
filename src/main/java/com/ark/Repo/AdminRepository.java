package com.ark.Repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ark.model.AdminActionLog;

public interface AdminRepository extends JpaRepository<AdminActionLog, Long> {
    Optional<AdminActionLog> findByUsername(String username);
 }
