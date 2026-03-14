package com.ou.springcode.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ou.springcode.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // tự động có những methods CRUD
}