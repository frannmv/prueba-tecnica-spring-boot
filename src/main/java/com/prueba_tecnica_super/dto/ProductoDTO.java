package com.prueba_tecnica_super.dto;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class ProductoDTO {

    private Long id;
    private String nombre;
    private String categoria;
    private BigDecimal precio;

    public ProductoDTO(Long id, String nombre, String categoria, BigDecimal precio) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }
}
