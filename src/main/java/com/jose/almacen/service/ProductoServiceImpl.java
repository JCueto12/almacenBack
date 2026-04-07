package com.jose.almacen.service;

import com.jose.almacen.dto.ProductoRequest;
import com.jose.almacen.dto.ProductoResponse;
import com.jose.almacen.entities.Producto;
import com.jose.almacen.enums.Categoria;
import com.jose.almacen.exceptions.RecursoNoEncontradoException;
import com.jose.almacen.mappers.ProductoMapper;
import com.jose.almacen.repositories.ProductoRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
//Ctrl + i para crear los metodos a implementar

@Service
@AllArgsConstructor
@Transactional
//Indica que los metodos van a ser transaccionales
// son un conjunto de procesos de manera secuencial y de fallar alguna se debe retornar un rollback
//cubre todos los metodos que tiene @Override
@Slf4j //permite la generacion de log en la consola
public class ProductoServiceImpl implements ProductoService{

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {
        log.info("Listando los productos");
        return productoRepository.findAll().stream()
                .map(productoMapper::entidadARespuesta).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponse obtenerPorID(Long id) {
        return productoMapper.entidadARespuesta(obtenerProductoOException(id));
    }

    @Override
    public ProductoResponse registrar(ProductoRequest request) {
        log.info("Registrando nuevo producto...");

        Categoria categoria = Categoria.obtenerCategoriaPorDescripcion(request.categoria());
        Producto producto = productoMapper.requestAEntidad(request, categoria);
        productoRepository.save(producto);

        log.info("Nuevo producto {} registrado", producto);
        return productoMapper.entidadARespuesta(producto);
    }

    @Override
    public ProductoResponse actualizar(ProductoRequest request, Long id) {
        Producto producto = obtenerProductoOException(id);
        log.info("Actualizando producto con id {}", id);

        Categoria categoria = Categoria.obtenerCategoriaPorDescripcion(request.categoria());

        producto.actualizar(
                request.nombre(),
                categoria,
                request.precio(),
                request.cantidad()
        );
        //productoRepository.save(producto); no se pone por que se guarda automaticamente
        log.info("Producto {} actualizado correctamente", producto.getNombre());
        return productoMapper.entidadARespuesta(producto);
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = obtenerProductoOException(id);
        log.info("Eliminando producto con id: {}", id);
        productoRepository.delete(producto);
        log.info("Producto con id {} eliminado", id);
    }


    private Producto obtenerProductoOException(Long id){
        log.info("Buscando producto con id: {}", id);//nomencalatura parametrizador
        return productoRepository.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException("Producto no encontrado con id: " +id));
    }
}
