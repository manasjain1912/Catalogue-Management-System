package com.example.catalog_management_system.repository;

import com.example.catalog_management_system.entity.User;
import com.example.catalog_management_system.enums.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findFirstByEmail(String email);

    User findByRole(UserRole userRole);
}
