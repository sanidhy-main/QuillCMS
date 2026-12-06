package com.sanidhy.quillcms.controller;

import com.sanidhy.quillcms.service.UserService;
import com.sanidhy.quillcms.dto.user.CreateUserDTO;
import com.sanidhy.quillcms.dto.user.UserResponseDTO;
import com.sanidhy.quillcms.dto.user.UpdateUserDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserResponseDTO register(@Valid @RequestBody CreateUserDTO dto) {
        return service.createUser(dto);
    }

    @GetMapping("/{id}")
    public UserResponseDTO viewProfile(@PathVariable long id) {
        return service.getUserById(id);
    }

    @GetMapping("/me")
    public UserResponseDTO viewMe(Authentication authentication) {
        String username = authentication.getName();
        return service.getUserByUsername(username);
    }

    @PatchMapping("/me")
    public UserResponseDTO editMe(Authentication authentication, @Valid @RequestBody UpdateUserDTO dto) {
        String username = authentication.getName();
        return service.updateUser(username, dto);
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteMe(Authentication authentication) {
        String username = authentication.getName();
        service.deleteUserByUsername(username);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/following")
    public Set<UserResponseDTO> getFollowing(@PathVariable long id) {
        return service.getFollowingSet(id);
    }

    @PostMapping("/{id}/following")
    public ResponseEntity<Void> followUser(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        service.followUser(username, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/following")
    public ResponseEntity<Void> unfollowUser(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        service.unfollowUser(username, id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/blocking")
    public Set<UserResponseDTO> getBlocking(@PathVariable long id) {
        return service.getBlockingSet(id);
    }

    @PostMapping("/{id}/blocking")
    public ResponseEntity<Void> blockUser(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        service.blockUser(username, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/blocking")
    public ResponseEntity<Void> unblockUser(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        service.unblockUser(username, id);
        return ResponseEntity.noContent().build();
    }
}
