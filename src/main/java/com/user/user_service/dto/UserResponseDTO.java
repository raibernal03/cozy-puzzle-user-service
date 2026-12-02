package com.user.user_service.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserResponseDTO {
    private Long id;
    private String username;
    private int level;

    public UserResponseDTO(Long id, String username, int level) {
        this.id = id;
        this.username = username;
        this.level = level;
    }

}
