package com.prueba_tecnica_super.controller;

import com.prueba_tecnica_super.dto.VentaDTO;
import com.prueba_tecnica_super.mapper.Mapper;
import com.prueba_tecnica_super.model.Venta;
import com.prueba_tecnica_super.service.VentaService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping
    public VentaDTO nuevaVenta(@RequestBody Venta venta) {
        Venta v = this.ventaService.create(venta);
        return Mapper.toDto(v);
    }

    @GetMapping
    public List<VentaDTO> obtenerVentas(@RequestParam(required = true) Long sucursal_id,
                                        @RequestParam(required = true) LocalDate fecha) {
        List<Venta> ventas = this.ventaService.obtenerVentasPorSucursalYFecha(sucursal_id, fecha);
        return ventas.stream().map(Mapper::toDto).toList();
    }

    @DeleteMapping("/{id}")
    public void eliminarVenta(@PathVariable Long id) {
        this.ventaService.eliminarVenta(id);
    }
}
