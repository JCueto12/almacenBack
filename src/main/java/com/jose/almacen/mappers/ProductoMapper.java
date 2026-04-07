package com.jose.almacen.mappers;

import com.jose.almacen.dto.ProductoRequest;
import com.jose.almacen.dto.ProductoResponse;
import com.jose.almacen.entities.Producto;
import com.jose.almacen.enums.Categoria;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto requestAEntidad(ProductoRequest request, Categoria categoria){
        if (request == null) return null;

        return Producto.builder()
                .nombre(request.nombre())
                .precio(request.precio())
                .categoria(categoria)
                .cantidad(request.cantidad())
                .build();//Genera un nuevo producto
    }

    public ProductoResponse entidadARespuesta(Producto producto){
        if (producto == null) return null;

        return new ProductoResponse(producto.getId(),
                producto.getNombre(),
                producto.getCategoria().getDescripcion(),
                producto.getPrecio(),
                producto.getCantidad());
    }
}
