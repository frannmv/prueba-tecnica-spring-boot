package com.prueba_tecnica_super.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter @Setter
@Entity
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Sucursal sucursal;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "venta_id")
    private List<DetalleVenta> detalle;
    private LocalDate fecha;

    public Venta(){}

    public Venta(Sucursal sucursal, List<DetalleVenta> detalle) {
        this.sucursal = sucursal;
        this.detalle = detalle;
        this.fecha = LocalDate.now();
    }

    public void agregarDetalleVenta(DetalleVenta detalleVenta) {
        detalle.add(detalleVenta);
    }

    public Double getTotal() {
        return detalle.stream().mapToDouble(DetalleVenta::getSubtotal).sum();
    }
}
