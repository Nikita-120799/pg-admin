package com.pg.auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pg.auth_service.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

	public Optional<User> findByUsername(String name);

}
