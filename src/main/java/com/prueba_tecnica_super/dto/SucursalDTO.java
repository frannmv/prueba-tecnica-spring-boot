package com.prueba_tecnica_super.dto;

import lombok.Getter;

@Getter
public class SucursalDTO {

    private Long id;
    private String nombre;
    private String direccion;

    public SucursalDTO(Long id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
    }
}
