package com.sio.backend.auth;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserUpdateDTO(
   @NotNull UserRole role,

   @NotNull Boolean isActive,

   @Size(min = 8, max = 72) String password
)
{}
