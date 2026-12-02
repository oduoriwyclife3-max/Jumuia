package com.task.jumuia.users.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class UserResponseDTO {
    private UUID uuid;
    private String username;
    private String firstName;
    private String otherNames;
    private String email;
    private String phoneNumber;
    private String imageUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean enable2Fa;
    private boolean active;
    private LocalDateTime passwordExpiry;

}
