package com.prueba_tecnica_super.service;

import com.prueba_tecnica_super.model.Producto;
import com.prueba_tecnica_super.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> getProductos() {
        return this.productoRepository.findAll();
    }

    public Producto findById(Long id) {
        return productoRepository.findById(id).orElse(null);
    }

    public Producto create(Producto producto) {
        return productoRepository.save(producto);
    }

    public void delete(Long id) {
        productoRepository.delete(this.findById(id));
    }

    //TODO - ¿se persiste el cambio? - se persiste si se agrega @Transactional
    @Transactional
    public void update(Long id, Producto nuevo) {
        Producto viejo = this.findById(id);

        //TODO - Validaciones
        viejo.setNombre(nuevo.getNombre());
        viejo.setPrecio(nuevo.getPrecio());
        viejo.setCategoria(nuevo.getCategoria());
    }
}
