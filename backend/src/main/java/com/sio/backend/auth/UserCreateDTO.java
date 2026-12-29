package com.sio.backend.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserCreateDTO(
        @NotBlank @Size(max = 50) String username,

        @NotBlank @Size(min = 8, max = 72) String password,

        @NotNull UserRole role)
{}
