package com.jose.almacen.repositories;

import com.jose.almacen.entities.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Long>{
    Boolean existsByNombreIgnoreCase(String nombre);

    Boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}
