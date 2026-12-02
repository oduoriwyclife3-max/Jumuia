package com.task.jumuia.users.repository;

import com.task.jumuia.users.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByUuid(UUID uuid);

    Optional<Role> findByName(String name);

    boolean existsByName(String name);
}
