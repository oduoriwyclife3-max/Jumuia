package com.task.jumuia.users.service;

import com.task.jumuia.exceptions.ResourceNotFoundException;
import com.task.jumuia.users.dto.RolesRequestDTO;
import com.task.jumuia.users.dto.RolesResponseDTO;
import com.task.jumuia.users.entity.Role;
import com.task.jumuia.users.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class RoleService {
    private final RoleRepository roleRepo;

    private Role findByUuid(UUID uuid){
        return roleRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("Role does not exists"));
    }

    public List<RolesResponseDTO> findAllRoles(){
        return roleRepo.findAll().stream().map(this::mapToResponseDTO).toList();
    }

    @Transactional
    public RolesResponseDTO createRole(RolesRequestDTO req){
        if (roleRepo.existsByName(req.getName())){
            throw new IllegalArgumentException("Role by this name already exists");
        }

        Role role = Role.builder()
                .name(req.getName())
                .build();

        return mapToResponseDTO(roleRepo.save(role));
    }

    @Transactional
    public void updateRole(UUID uuid, RolesRequestDTO req){
        Role role = roleRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("Role unavailable"));

        if (req.getName() != null){
            if (!req.getName().equals(role.getName())){
                throw new IllegalArgumentException("Role with this name already exists");
            }
            role.setName(req.getName());
        }
        roleRepo.save(role);
    }
    @Transactional
    public void deleteRole(UUID uuid){
        Role role = findByUuid(uuid);
        roleRepo.delete(role);
    }

    private RolesResponseDTO mapToResponseDTO(Role role) {
        return RolesResponseDTO.builder()
                .uuid(role.getUuid())
                .name(role.getName())
                .build();
    }
}
