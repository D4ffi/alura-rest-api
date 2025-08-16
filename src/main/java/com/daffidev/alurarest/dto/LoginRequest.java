package com.daffidev.alurarest.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "El login es obligatorio")
        String login,

        @NotBlank(message = "La contraseña es obligatoria")
        String password
) {
}