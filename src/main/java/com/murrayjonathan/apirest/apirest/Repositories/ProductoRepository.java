package com.murrayjonathan.apirest.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.murrayjonathan.apirest.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
}
