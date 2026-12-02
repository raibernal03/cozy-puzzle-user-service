package com.user.user_service.repository;

import com.user.user_service.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    public List<User> findByUsernameContaining(String username);
}
