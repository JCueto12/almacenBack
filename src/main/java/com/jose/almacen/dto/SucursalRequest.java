package com.jose.almacen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SucursalRequest(

        @NotBlank(message = "El nombre es requerido")
        @Size(min =5, max = 50, message = "El nombre debe tener entre 5 y 50 caracteres")
        String nombre,

        @Size(max = 150, message = "La direccion debe tener máximon 150 caracteres")
        String direccion
) {
}
