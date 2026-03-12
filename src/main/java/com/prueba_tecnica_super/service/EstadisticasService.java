package com.prueba_tecnica_super.service;

import com.prueba_tecnica_super.dto.EstadisticasDTO;
import com.prueba_tecnica_super.repository.DetalleVentaRepository;
import org.springframework.stereotype.Service;

@Service
public class EstadisticasService {

    private DetalleVentaRepository detalleVentaRepository;

    public EstadisticasService(DetalleVentaRepository detalleVentaRepository) {
        this.detalleVentaRepository = detalleVentaRepository;
    }

    public Object[] getProductoMasVendido() {
        return this.detalleVentaRepository.getProductosMasVendidos().get(0);
    }
}
