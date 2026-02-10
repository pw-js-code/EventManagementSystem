package com.crm.eventmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.crm.eventmanagementsystem.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}