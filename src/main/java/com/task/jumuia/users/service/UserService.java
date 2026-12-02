package com.task.jumuia.users.service;

import com.task.jumuia.exceptions.ResourceNotFoundException;
import com.task.jumuia.users.dto.UserRequestDTO;
import com.task.jumuia.users.dto.UserResponseDTO;
import com.task.jumuia.users.entity.User;
import com.task.jumuia.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    private User findByUuid(UUID uuid){
        return userRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("User does not Exist!"));
    }

    private User findByUsername(String username){
        return userRepo.findByUsername(username)
                .orElseThrow(()-> new ResourceNotFoundException("User of name " + username + " does not exists"));
    }

    public UserResponseDTO getUser(UUID uuid){
        return mapToResponseDTO(findByUuid(uuid));
    }
    public List<UserResponseDTO> getUsers(){
        return userRepo.findAll()
                .stream().map(this::mapToResponseDTO)
                .toList();

    }

    @Transactional
    public void createUser(UserRequestDTO req){
        if (userRepo.existsByEmail(req.getEmail())){
            throw new IllegalArgumentException("User with email " + req.getEmail() + " already exists");
        }
        if (userRepo.existsByUsername(req.getUsername())){
            throw new IllegalArgumentException("User " + req.getUsername() + " already exists");
        }
        User user = User.builder()
                .username(req.getUsername())
                .firstName(req.getFirstName())
                .otherNames(req.getOtherNames())
                .email(req.getEmail())
                .phoneNumber(req.getPhoneNumber())
                .imageUrl(req.getImageUrl())
                .password(passwordEncoder.encode(req.getPassword()))
                .passwordExpiry(LocalDateTime.now().plusDays(90))
                .createdAt(LocalDateTime.now())
                .updatedAt(req.getUpdatedAt())
                .enable2Fa(req.isEnable2Fa())
                .active(req.isActive())
                .build();

        mapToResponseDTO(userRepo.save(user));
    }
    @Transactional
    public void updateUser(UUID uuid, UserRequestDTO req){
        User user = userRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("User does not exist"));

        if (req.getUsername() != null && !req.getUsername().equals(user.getUsername())){
            if (userRepo.existsByUsername(req.getUsername())){
                throw new IllegalArgumentException("User with " + req.getUsername() + " Already exists");
            }
            user.setUsername(req.getUsername());
        }

        if (req.getEmail() != null && !req.getEmail().equals(user.getEmail())){
            if(userRepo.existsByEmail(req.getEmail())){
                throw new IllegalArgumentException("User with this email already exists");
            }
            user.setEmail(req.getEmail());
        }

        if (req.getFirstName() != null ){
            user.setFirstName(req.getFirstName());
        }

        if (req.getOtherNames() != null ){
            user.setOtherNames(req.getOtherNames());
        }

        if (req.getPhoneNumber() != null ){
            user.setPhoneNumber(req.getPhoneNumber());
        }
        if (req.getImageUrl() != null){
            user.setImageUrl(req.getImageUrl());
        }

        user.setUpdatedAt(LocalDateTime.now());

        userRepo.save(user);

    }

    @Transactional
    public void toggleStatus(UUID uuid){
        User user = userRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("User does not exists"));

        user.setActive(!user.isActive());

        userRepo.save(user);
    }

    @Transactional
    public void toggle2Fa(UUID uuid){
        User user = userRepo.findByUuid(uuid)
                .orElseThrow(()-> new ResourceNotFoundException("User does not exists"));
        user.setEnable2Fa(!user.isEnable2Fa());
        userRepo.save(user);
    }
    @Transactional
    public void deleteUser(UUID uuid){
        User user = findByUuid(uuid);
        userRepo.delete(user);
    }


    private UserResponseDTO mapToResponseDTO(User user) {
        return UserResponseDTO.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .otherNames(user.getOtherNames())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .passwordExpiry(user.getPasswordExpiry())
                .imageUrl(user.getImageUrl())
                .active(user.isActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .enable2Fa(user.isEnable2Fa())
                .build();
    }

}
