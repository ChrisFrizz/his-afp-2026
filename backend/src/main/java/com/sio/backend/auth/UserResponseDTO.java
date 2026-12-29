package com.sio.backend.auth;

import io.swagger.v3.oas.annotations.media.Schema;

public record UserResponseDTO(
        @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
        Integer id,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
        String username,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
        UserRole role,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED)
        boolean isActive)
{}
