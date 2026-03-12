package com.prueba_tecnica_super.controller;

import com.prueba_tecnica_super.dto.EstadisticasDTO;
import com.prueba_tecnica_super.mapper.Mapper;
import com.prueba_tecnica_super.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/producto-mas-vendido")
    public EstadisticasDTO getProductoMasVendido() {

        Object[] resultado = this.estadisticasService.getProductoMasVendido();
        return Mapper.toDto(resultado);
    }
}
