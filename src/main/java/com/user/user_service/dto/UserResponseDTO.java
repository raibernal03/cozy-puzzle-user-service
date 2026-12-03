package com.user.user_service.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserResponseDTO {
    private Long id;
    private String username;
    private int level;
    private int points;

    public UserResponseDTO(Long id, String username, int level, int points) {
        this.id = id;
        this.username = username;
        this.level = level;
        this.points = points;
    }

}
