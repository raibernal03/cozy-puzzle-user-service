
package com.user.user_service.services;

import com.user.user_service.dto.PointsAwardRequestDTO;
import com.user.user_service.dto.UserRequestDTO;
import com.user.user_service.dto.UserResponseDTO;
import com.user.user_service.models.User;
import com.user.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.user.user_service.config.LevelConfig;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final LevelConfig levelConfig;

    public UserService(UserRepository userRepository, LevelConfig levelConfig) {
        this.userRepository = userRepository;
        this.levelConfig = levelConfig;
    }

    // Convert User entity into UserResponseDTO
    private UserResponseDTO convertToDTO(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getLevel(),
                user.getPoints()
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


    // We only need the username the user wants in order to create a user, ID is auto generated and the user automatically starts at level 1.
    public UserResponseDTO createUser(UserRequestDTO request) {

        User user = new User();

        user.setUsername(request.getUsername());
        user.setLevel(1);
        user.setPoints(0);

        User savedUser = userRepository.save(user);

        return convertToDTO(savedUser);
    }


//    This method calculates the points it reads from the user and returns a level based on that
    private int calculateLevel(int points) {

        int level = 1;

        for (int threshold : levelConfig.getThresholds()) {

            if (points >= threshold) {
                level++;
            } else {
                break;
            }
        }

        return level;
    }

    @Transactional
    public UserResponseDTO awardPoints(Long id, PointsAwardRequestDTO request) {

        // Find the player
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        // Get the points earned
        int pointsEarned = request.getPointsEarned();

        // Validate points
        if (pointsEarned <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Points earned must be greater than zero"
            );
        }

        // Add points to the player's total
        int newTotalPoints = user.getPoints() + pointsEarned;
        user.setPoints(newTotalPoints);

        // Calculate the player's new level
        int newLevel = calculateLevel(newTotalPoints);
        user.setLevel(newLevel);

        // Save the updated player
        User updatedUser = userRepository.save(user);

        return convertToDTO(updatedUser);
    }




}
