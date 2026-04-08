package com.jose.almacen.service;


import com.jose.almacen.dto.SucursalRequest;
import com.jose.almacen.dto.SucursalResponse;
import com.jose.almacen.entities.Producto;
import com.jose.almacen.entities.Sucursal;
import com.jose.almacen.enums.Categoria;
import com.jose.almacen.exceptions.RecursoNoEncontradoException;
import com.jose.almacen.mappers.SucursalMapper;
import com.jose.almacen.repositories.SucursalRepository;
import com.jose.almacen.utils.StringCustomUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Transactional
@Slf4j
public class SucursalServiceImpl implements SucursalService{

    private final SucursalRepository sucursalRepository;

    private final SucursalMapper sucursalMapper;

    @Override
    @Transactional(readOnly = true)
    public List<SucursalResponse> listar() {
        log.info("Listando las sucursales");
        return sucursalRepository.findAll().stream()
                .map(sucursalMapper::entidadARespuesta).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SucursalResponse obtenerPorID(Long id) {
        return sucursalMapper.entidadARespuesta(obtenerSucursalOException(id));
    }

    @Override
    public SucursalResponse registrar(SucursalRequest request) {

        Sucursal sucursal = sucursalMapper.requestAEntidad(request);
        String nombre = StringCustomUtils.quitarAcentos(sucursal.getNombre());

        validarNombre(nombre);
        sucursal.setNombre(nombre);
        sucursalRepository.save(sucursal);
        return sucursalMapper.entidadARespuesta(sucursal);
    }

    @Override
    public SucursalResponse actualizar(SucursalRequest request, Long id) {
        log.info("Actualizando la sucursal con id {}", id);
        Sucursal sucursal = obtenerSucursalOException(id);

        validarCamnbios(request, id);
        sucursal.actualizar(
                request.nombre(),
                request.direccion()
        );
        //productoRepository.save(producto); no se pone por que se guarda automaticamente
        log.info("Sucursal {} actualizada correctamente", sucursal.getNombre());
        return sucursalMapper.entidadARespuesta(sucursal);
    }

    @Override
    public void eliminar(Long id) {
        Sucursal sucursal = obtenerSucursalOException(id);
        sucursalRepository.delete(sucursal);
    }

    private Sucursal obtenerSucursalOException(Long id) {
        log.info("Buscando sucursal con id: {}", id);
        return sucursalRepository.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException("Sucursal no encontrado con id: " + id));
    }

    private void validarNombre(String nombre) {
        if(sucursalRepository.existsByNombreIgnoreCase(nombre))
            throw new RuntimeException("Ya existe una sucursal con el nombre: " + nombre);
    }

    private void validarCamnbios(SucursalRequest request, Long id) {
        if(sucursalRepository.existsByNombreIgnoreCaseAndIdNot(request.nombre(),id))
            throw new RuntimeException("Ya existe una sucursal con el nombre: " + request.nombre());
    }
}
