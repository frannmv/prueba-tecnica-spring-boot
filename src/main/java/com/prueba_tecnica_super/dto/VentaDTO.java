package com.prueba_tecnica_super.dto;

import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
public class VentaDTO {

    private Long id;
    private Long sucursalId;
    private List<DetalleVentaDTO> detalle;
    private LocalDate fecha;
    private Double total;

    public VentaDTO(Long id, Long sucursalId, List<DetalleVentaDTO> detalle, LocalDate fecha, Double total) {
        this.id = id;
        this.sucursalId = sucursalId;
        this.detalle = detalle;
        this.fecha = fecha;
        this.total = total;
    }
}
