package com.sio.backend.auth;

import jakarta.validation.constraints.NotNull;

public record UserStatusDTO(
        @NotNull Boolean isActive
)
{}
