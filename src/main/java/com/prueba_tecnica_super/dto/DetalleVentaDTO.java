package com.prueba_tecnica_super.dto;

import lombok.Getter;

@Getter
public class DetalleVentaDTO {

    private Long id;
    private Long productoId;
    private String nombreProducto;
    private int cantidad;
    private Double precioUnitario;
    private Double subTotal;

    public DetalleVentaDTO(Long id, Long productoId, String nombreProducto, int cantidad, Double precioUnitario, Double subTotal) {
        this.id = id;
        this.productoId = productoId;
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.subTotal = subTotal;
    }
}
