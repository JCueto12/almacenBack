package com.jose.almacen.service;

import com.jose.almacen.dto.ProductoRequest;
import com.jose.almacen.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {

    List<ProductoResponse>listar();

    ProductoResponse obtenerPorID(Long id);

    ProductoResponse registrar(ProductoRequest request);

    ProductoResponse actualizar(ProductoRequest request, Long id);

    void eliminar(Long id);
}
