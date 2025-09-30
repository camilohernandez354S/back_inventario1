package com.adso.inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adso.inventario.producto.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

}

