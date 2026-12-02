package com.task.jumuia.users.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "jumuia_user_table")

public class User {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(unique = true, nullable = false, updatable = false)
   private Long userId;

   @Column(unique = true, nullable = false, updatable = false)
   private UUID uuid;

   @Column(unique = true, nullable = false)
   private String username;

   @Column(nullable = false)
   private String password;

   @Column(nullable = false)
   private String firstName;

   @Column(nullable = false)
   private String otherNames;

   @Column(nullable = false)
   private String phoneNumber;

   @Column(nullable = false)
   private String email;

   @Builder.Default
   @Column(nullable = false)
   private boolean firstLogin = true;

   private String profileRef;

   @Builder.Default
   @Column(nullable = false)
   private boolean active = false;


   private String imageUrl;

   @Column(nullable = false)
   private boolean enable2Fa;

   @Builder.Default
   private int failedLoginAttempts = 0;

    @Builder.Default
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles_table",

            joinColumns = @JoinColumn(name = "user_id"),

            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    private LocalDateTime passwordExpiry;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        if (uuid == null) uuid = UUID.randomUUID();
        createdAt = updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() { updatedAt = LocalDateTime.now(); }
}
