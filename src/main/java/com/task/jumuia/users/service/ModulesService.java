package com.task.jumuia.users.service;

import com.task.jumuia.exceptions.ResourceNotFoundException;
import com.task.jumuia.users.dto.ModulesRequestDTO;
import com.task.jumuia.users.dto.ModulesResponseDTO;
import com.task.jumuia.users.entity.Modules;
import com.task.jumuia.users.repository.ModulesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ModulesService {
    private final ModulesRepository modRepo;

    private Modules findEntity(UUID uuid){
        return modRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("Module Does Not Exist"));
    }

    private Modules findEntity(String name){
        return modRepo.findByName(name)
                .orElseThrow(()-> new ResourceNotFoundException("Module does not exist"));
    }

    public List<ModulesResponseDTO> getModules() {
        return modRepo.findAll().stream().map(this::mapToResponseDTO).toList();
    }

    public ModulesResponseDTO getModule(UUID uuid) {
        return mapToResponseDTO(modRepo.save(findEntity(uuid)));
    }

    public ModulesResponseDTO getModuleByName(String name) {
        return mapToResponseDTO(modRepo.save(findEntity(name)));
    }

    @Transactional
    public void createModule(ModulesRequestDTO req) {
        if (modRepo.existsByName(req.getName())){
            throw new RuntimeException("Module named " + req.getName() + " already exists");
        }

        modRepo.save(Modules.builder()
                .name(req.getName())
                .build());
    }

    @Transactional
    public void updateModule(UUID uuid, ModulesRequestDTO req) {
        Modules mod = findEntity(uuid);

        if (req.getName() != null && !req.getName().equals(mod.getName())){
            if (modRepo.existsByName(req.getName())){
                throw new RuntimeException("This module name already Exists");
            }
            mod.setName(req.getName());
        }
    }

    @Transactional
    public void deleteModule(UUID uuid) {
        Modules mod = findEntity(uuid);
        modRepo.delete(mod);
    }
    private ModulesResponseDTO mapToResponseDTO(Modules mod){
        return ModulesResponseDTO.builder()
                .uuid(mod.getUuid())
                .name(mod.getName())
                .build();
    }
}

