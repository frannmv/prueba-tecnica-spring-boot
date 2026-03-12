package com.prueba_tecnica_super.controller;

import com.prueba_tecnica_super.dto.SucursalDTO;
import com.prueba_tecnica_super.mapper.Mapper;
import com.prueba_tecnica_super.model.Sucursal;
import com.prueba_tecnica_super.service.SucursalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    private final SucursalService sucursalService;

    public SucursalController(SucursalService service) {
        this.sucursalService = service;
    }

    @GetMapping
    public List<SucursalDTO> getSucursales() {

        return sucursalService.getSucursales()
                .stream()
                .map(Mapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public SucursalDTO getSucursal(@PathVariable Long id) {
        return Mapper.toDto(sucursalService.findById(id));
    }

    @PostMapping
    public SucursalDTO addSucursal(@RequestBody Sucursal sucursal) {
        return Mapper.toDto(sucursalService.create(sucursal));
    }

    @PutMapping("/{id}")
    public void updateSucursal(@PathVariable Long id, @RequestBody Sucursal sucursal) {
        this.sucursalService.update(id, sucursal);
    }

    @DeleteMapping("/{id}")
    public void deleteSucursal(@PathVariable Long id) {
        this.sucursalService.delete(id);
    }
}
