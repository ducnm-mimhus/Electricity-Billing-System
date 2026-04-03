package com.billing.system.springtraining.repository;

import com.billing.system.springtraining.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.binding.QuerydslPredicate;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByFullNameContainingIgnoreCase(String keyword);

    boolean existsByUserName(String userName);

    Optional<User> findByUserName(String userName);
}
