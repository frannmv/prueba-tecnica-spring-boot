package com.prueba_tecnica_super.service;

import com.prueba_tecnica_super.model.Sucursal;
import com.prueba_tecnica_super.repository.SucursalRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    public SucursalService(SucursalRepository sucursalRepository) {
        this.sucursalRepository = sucursalRepository;
    }

    public List<Sucursal> getSucursales() {
        return sucursalRepository.findAll();
    }

    public Sucursal findById(Long id) {
        return sucursalRepository.findById(id).orElse(null);
    }

    public Sucursal create(Sucursal sucursal) {
        return sucursalRepository.save(sucursal);
    }

    public void delete(Long id) {
        sucursalRepository.delete(this.findById(id));
    }

    //TODO - ¿se persiste el cambio?
    @Transactional
    public void update(Long id, Sucursal nueva) {
        Sucursal vieja = this.findById(id);

        if(!nueva.getNombre().isBlank() || !nueva.getNombre().isEmpty()) {
            vieja.setNombre(nueva.getNombre());
        }
        if(!nueva.getDireccion().isBlank() || !nueva.getDireccion().isEmpty()) {
            vieja.setDireccion(nueva.getDireccion());
        }

    }
}
