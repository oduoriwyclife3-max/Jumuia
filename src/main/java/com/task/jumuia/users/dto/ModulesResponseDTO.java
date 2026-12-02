package com.task.jumuia.users.dto;

import lombok.*;

import java.util.UUID;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ModulesResponseDTO {
    private UUID uuid;
    private String name;
}
