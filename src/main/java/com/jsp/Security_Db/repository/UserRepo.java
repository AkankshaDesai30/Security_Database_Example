package com.jsp.Security_Db.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Security_Db.entity.UserEntity;

public interface UserRepo extends JpaRepository<UserEntity, Integer> {
	Optional<UserEntity> findByusername(String username);
}
