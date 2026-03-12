package com.prueba_tecnica_super.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter @Setter
@Entity
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Producto producto;
    private int cantidad;
    private Double precioUnitario;

    public DetalleVenta(){}

    public DetalleVenta(Producto producto, int cantidad, Double precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public Double getSubtotal() {
        return this.cantidad * this.precioUnitario;
    }
}
