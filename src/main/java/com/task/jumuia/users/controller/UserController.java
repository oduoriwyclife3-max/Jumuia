package com.task.jumuia.users.controller;

import com.task.jumuia.users.dto.UserRequestDTO;
import com.task.jumuia.users.dto.UserResponseDTO;
import com.task.jumuia.users.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getUsers(){
        return ResponseEntity.ok(userService.getUsers());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<UserResponseDTO> getUserByUuid(@PathVariable UUID uuid){
        return ResponseEntity.ok(userService.getUser(uuid));
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserRequestDTO req){
        userService.createUser(req);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<?> updateUser(@PathVariable UUID uuid, @RequestBody UserRequestDTO req){
        userService.updateUser(uuid, req);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PatchMapping("/toggleStatus/{uuid}")
    public ResponseEntity<?> toggleStatus(@PathVariable UUID uuid){
        userService.toggleStatus(uuid);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @PatchMapping("/toggle2fa/{uuid}")
    public ResponseEntity<?> toggle2FA(@PathVariable UUID uuid){
        userService.toggle2Fa(uuid);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<?> deleteUser(@PathVariable UUID uuid){
        userService.deleteUser(uuid);
        return ResponseEntity.noContent().build();
    }
}