package com.task.jumuia.users.dto;

import com.task.jumuia.users.entity.Role;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDTO {
    private String username;
    private String firstName;
    private String otherNames;
    private String email;
    private String phoneNumber;
    private String imageUrl;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean enable2Fa;
    private boolean active;
    private Set<Role> roles;
    private LocalDateTime passwordExpiry;

}
