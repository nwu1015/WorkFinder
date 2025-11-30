package com.example.workfinder.repository;

import com.example.workfinder.entity.User;
import com.example.workfinder.entity.UserRole;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    @Query("SELECT u FROM User u WHERE u.email = :email")
    Optional<User> findByEmailCustom(@Param("email") String email);

    List<User> findByRoleNamed(@Param("role") UserRole role);

    Optional<User> findByPhone(String phone);

    boolean existsByEmail(String email);
}
