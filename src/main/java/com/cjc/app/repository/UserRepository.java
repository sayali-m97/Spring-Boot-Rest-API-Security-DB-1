package com.cjc.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cjc.app.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	User findByUserName(String username);
}
