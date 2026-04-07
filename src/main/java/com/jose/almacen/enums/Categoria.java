package com.jose.almacen.enums;


import com.jose.almacen.exceptions.RecursoNoEncontradoException;
import com.jose.almacen.utils.StringCustomUtils;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Categoria {
    ALIMENTO("Alimento"),
    HIGIENE("Higiene"),
    JUGUETE("Juguete"),
    ELECTRONICA("Electrónica"),
    ROPA("Ropa"),
    ACCESORIO("Accesorio"),
    FARMACIA("Farmacia");

    private final String descripcion;

    public static Categoria obtenerCategoriaPorDescripcion(String descripcion){
        String descripcionNormalizada = StringCustomUtils.quitarAcentos(descripcion);
        for(Categoria categoria : values()){
            if (StringCustomUtils.quitarAcentos(categoria.descripcion)
                    .equalsIgnoreCase(descripcionNormalizada.trim()))
                return categoria;
        }throw new RecursoNoEncontradoException("No existe una categoria con la descripción: " +descripcion);
    }
}
