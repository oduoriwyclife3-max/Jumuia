package com.task.jumuia.users.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "jumuia_permissions_tabe")
public class Permissions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false, updatable = false)
    private Long permissionsId;

    @Column(unique = true,nullable = false, updatable = false)
    private UUID uuid;

    @PrePersist
    public void generateUuid(){
        if (uuid == null) uuid = UUID.randomUUID();
    }

    @Column
    private String name;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "module_id")
    private Modules modules;



}
