package com.prueba_tecnica_super.controller;

import com.prueba_tecnica_super.dto.ProductoDTO;
import com.prueba_tecnica_super.mapper.Mapper;
import com.prueba_tecnica_super.model.Producto;
import com.prueba_tecnica_super.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService service) {
        this.productoService = service;
    }

    @GetMapping
    public List<ProductoDTO> getProductos() {
        return productoService.getProductos()
                .stream()
                .map(Mapper::toDto)
                .toList();
    }

    @GetMapping("{id}")
    public ProductoDTO getProductoById(@PathVariable Long id) {
        return Mapper.toDto(productoService.findById(id));
    }

    @PostMapping
    public ProductoDTO addProducto(@RequestBody Producto producto) {
        return Mapper.toDto(productoService.create(producto));
    }

    @PutMapping("/{id}")
    public void updateProducto(@PathVariable Long id, @RequestBody Producto producto) {
        this.productoService.update(id, producto);
    }

    @DeleteMapping("/{id}")
    public void deleteProducto(@PathVariable Long id) {
        this.productoService.delete(id);
    }
}
