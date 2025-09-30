package com.adso.inventario.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adso.inventario.producto.Producto;
import com.adso.inventario.repository.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public void createProducto(Producto producto) {
        productoRepository.save(producto);
    }

    public List<Producto> verProductos() {
        return productoRepository.findAll();
    }

    @Transactional
    public Producto buscarProductoId(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    @Transactional
    public void eliminarProducto(Producto producto) {
        productoRepository.delete(producto);
    }

    @Transactional
    public Producto actualizarProducto(Long id, Producto producto) {
        producto.setId(id);
        return productoRepository.save(producto);
    }
}

