
package com.user.user_service.services;

import com.user.user_service.dto.UserResponseDTO;
import com.user.user_service.models.User;
import com.user.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Convert User entity into UserResponseDTO
    private UserResponseDTO convertToDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getLevel()
        );
    }

    // Get all users

    public List<UserResponseDTO> getAllUsers(String username) {

        List<User> users;

        if (username != null && !username.isBlank()) {
            users = userRepository.findByUsernameContaining(username);
        } else {
            users = userRepository.findAll();
        }

        return users.stream()
                .map(this::convertToDTO)
                .toList();
    }


    public UserResponseDTO getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        return convertToDTO(user);
    }



}
