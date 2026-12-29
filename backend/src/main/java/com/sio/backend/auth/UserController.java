package com.sio.backend.auth;

import com.sio.backend.generics.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@PreAuthorize("hasRole('AMM')")
class UserController {

    private final UserService service;

    UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<UserResponseDTO>> getUsers(){
        return ApiResponse.success(service.findAll());
    }

    @PostMapping
    public ApiResponse<UserResponseDTO> createUser(@Valid @RequestBody UserCreateDTO req){
        return ApiResponse.success(service.create(req));
    }

    @PutMapping("/{id}")
    public ApiResponse<UserResponseDTO> updateUser(
            @PathVariable Integer id, @Valid @RequestBody UserUpdateDTO req, Authentication auth){
        return ApiResponse.success(service.update(id, req, auth.getName()));
    }

    @PatchMapping("/{id}/status")
    public ApiResponse<UserResponseDTO> updateUserStatus(
            @PathVariable Integer id, @Valid @RequestBody UserStatusDTO req, Authentication auth){
        return ApiResponse.success(service.setStatus(id, req.isActive(), auth.getName()));
    }
}
