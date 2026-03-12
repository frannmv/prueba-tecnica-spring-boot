package com.prueba_tecnica_super.repository;

import com.prueba_tecnica_super.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta,Long> {

    List<Venta> findBySucursalIdAndFecha(Long sucursal_id, LocalDate fecha);
}
