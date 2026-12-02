package com.task.jumuia.users.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RolesResponseDTO {
    private UUID uuid;
    private String name;
}
