package com.prueba_tecnica_super.dto;

import lombok.Getter;

@Getter
public class EstadisticasDTO {

    private String nombreProducto;
    private Long cantidadVendida;

    public EstadisticasDTO(String nombreProducto, Long cantidadVendida) {
        this.nombreProducto = nombreProducto;
        this.cantidadVendida = cantidadVendida;
    }
}
