package com.jose.almacen.dto;

public record ErrorResponse(
        int codigo,
        String mensaje
) {
}
