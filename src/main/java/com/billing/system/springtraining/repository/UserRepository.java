package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByFullNameContainingIgnoreCase(String keyword);
}
