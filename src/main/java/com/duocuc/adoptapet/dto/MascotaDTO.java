package com.duocuc.adoptapet.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para crear o actualizar una mascota.
 * Contiene las validaciones necesarias para los datos de entrada.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MascotaDTO {

    @NotBlank(message = "El nombre es requerido")
    private String nombre;

    @NotBlank(message = "La especie es requerida")
    private String especie;

    private String raza;

    @NotNull(message = "La edad es requerida")
    @Min(value = 0, message = "La edad debe ser mayor o igual a 0")
    @Max(value = 30, message = "La edad debe ser menor o igual a 30")
    private Integer edad;

    private String descripcion;

    private String imagenUrl;

    private Boolean esFavorito;
}
