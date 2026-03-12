package com.prueba_tecnica_super.repository;

import com.prueba_tecnica_super.model.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    @Query("""
            SELECT dv.producto.nombre, COUNT(dv)
            FROM DetalleVenta dv
            GROUP BY dv.producto.id, dv.producto.nombre
            ORDER BY COUNT(dv) DESC
        """)
    List<Object[]> getProductosMasVendidos();
}
