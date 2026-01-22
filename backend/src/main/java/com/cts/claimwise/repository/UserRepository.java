package com.cts.claimwise.repository;

import com.cts.claimwise.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Boolean existsByEmail(String email);
    Optional<User> findByPolicyholderId(String policyholderId);
    Optional<User> findByResetToken(String resetToken);
}
