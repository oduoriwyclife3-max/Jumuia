package com.task.jumuia.users.controller;

import com.task.jumuia.users.dto.ModulesRequestDTO;
import com.task.jumuia.users.dto.ModulesResponseDTO;
import com.task.jumuia.users.service.ModulesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/api/v1/modules")
@RestController
@RequiredArgsConstructor
public class ModulesController {
    private final ModulesService modService;

    @GetMapping
    public ResponseEntity<List<ModulesResponseDTO>> getModules() {
        return ResponseEntity.ok(modService.getModules());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<ModulesResponseDTO> getModule(@PathVariable UUID uuid){
        return ResponseEntity.ok(modService.getModule(uuid));
    }

    @GetMapping("/name")
    public ResponseEntity<ModulesResponseDTO> getModule(@RequestParam String name){
        return ResponseEntity.ok(modService.getModuleByName(name));
    }

    @PostMapping
    public ResponseEntity<?> createModule(@RequestBody ModulesRequestDTO req){
        modService.createModule(req);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<?> updateModule(@PathVariable UUID uuid, @RequestBody ModulesRequestDTO req){
        modService.updateModule(uuid, req);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/{uuid}")
    public ResponseEntity<?> deleteModule(@PathVariable UUID uuid){
        modService.deleteModule(uuid);
        return ResponseEntity.noContent().build();
    }
}
