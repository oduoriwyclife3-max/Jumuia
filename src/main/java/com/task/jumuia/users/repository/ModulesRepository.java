package com.task.jumuia.users.repository;

import com.task.jumuia.users.entity.Modules;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ModulesRepository extends JpaRepository<Modules, Long> {
    Optional<Modules> findByUuid(UUID uuid);

    Optional<Modules> findByName(String name);

    boolean existsByName(String name);
}
