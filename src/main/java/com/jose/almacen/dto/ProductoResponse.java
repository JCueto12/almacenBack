package com.jose.almacen.dto;

import java.math.BigDecimal;

//Este no se valida por tema de que el sistema debe de seguir las reglas
public record ProductoResponse(
        Long id,
        String nombre,
        String categoria,
        BigDecimal precio,
        Integer cantidad
) {
}
