package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos requeridos para crear una nueva categoría")
public record CategoryRequestDTO(
        @NotBlank(message = "El nombre de la categoría no puede estar vacío")
        @Size(max = 100, message = "El nombre de la categoría no puede superar los 100 caracteres")
        @Schema(description = "Nombre único de la categoría", example = "Backend")
        String name,

        @Size(max = 255, message = "La descripción no puede superar los 255 caracteres")
        @Schema(description = "Descripción breve de la categoría", example = "Tareas relacionadas con API y base de datos")
        String description
) {}