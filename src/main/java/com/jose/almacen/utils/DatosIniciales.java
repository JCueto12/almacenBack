package com.jose.almacen.utils;


import com.jose.almacen.entities.Producto;
import com.jose.almacen.enums.Categoria;
import com.jose.almacen.repositories.ProductoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Slf4j
@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarDatosPrueba(
            ProductoRepository productoRepository
    ){
        return args -> {
            if(productoRepository.count() == 0){
                Producto prod1 = Producto.builder()
                        .nombre("Laptop Gamer")
                        .categoria(Categoria.ELECTRONICA)
                        .precio(BigDecimal.valueOf(1500))
                        .cantidad(10)
                        .build();
                Producto prod2 = Producto.builder()
                        .nombre("Mouse Inalámbrico")
                        .categoria(Categoria.ELECTRONICA)
                        .precio(BigDecimal.valueOf(25))
                        .cantidad(50)
                        .build();

                Producto prod3 = Producto.builder()
                        .nombre("Camiseta Deportiva")
                        .categoria(Categoria.ROPA)
                        .precio(BigDecimal.valueOf(20))
                        .cantidad(100)
                        .build();

                productoRepository.save(prod1);
                productoRepository.save(prod2);
                productoRepository.save(prod3);

                log.info("Se cargaron productos de prueba");
            }
        };
    }
}
