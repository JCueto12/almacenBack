package com.jose.almacen.mappers;


import com.jose.almacen.dto.SucursalRequest;
import com.jose.almacen.dto.SucursalResponse;
import com.jose.almacen.entities.Sucursal;
import org.springframework.stereotype.Component;

@Component
public class SucursalMapper {

    public Sucursal requestAEntidad(SucursalRequest request){
        if (request == null) return null;

        return Sucursal.builder()
                .nombre(request.nombre())
                .direccion(request.direccion())
                .build();
    }

    public SucursalResponse entidadARespuesta(Sucursal sucursal){
        if (sucursal == null) return null;

        return new SucursalResponse(
                sucursal.getId(),
                sucursal.getNombre(),
                sucursal.getDireccion());
    }

}
