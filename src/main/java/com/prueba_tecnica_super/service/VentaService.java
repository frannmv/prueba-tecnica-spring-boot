package com.prueba_tecnica_super.service;

import com.prueba_tecnica_super.model.Venta;
import com.prueba_tecnica_super.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public Venta create(Venta venta) {
        return ventaRepository.save(venta);
    }

    public List<Venta> obtenerVentasPorSucursalYFecha(Long sucursal_id, LocalDate fecha) {
        return this.ventaRepository.findBySucursalIdAndFecha(sucursal_id,fecha);
    }

    public void eliminarVenta(Long id) {
        Venta v = this.ventaRepository.findById(id).orElse(null);
        if(v != null) {
            this.ventaRepository.delete(v);
        }
    }
}
