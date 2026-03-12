package com.prueba_tecnica_super.mapper;

import com.prueba_tecnica_super.dto.*;
import com.prueba_tecnica_super.model.DetalleVenta;
import com.prueba_tecnica_super.model.Producto;
import com.prueba_tecnica_super.model.Sucursal;
import com.prueba_tecnica_super.model.Venta;

import java.util.List;

public class Mapper {

    public static ProductoDTO toDto(Producto p) {

        if(p == null) return null;

        return new ProductoDTO(
                p.getId(),
                p.getNombre(),
                p.getCategoria(),
                p.getPrecio()
        );
    }

    public static SucursalDTO toDto(Sucursal s) {

        if(s == null) return null;

        return new SucursalDTO(
                s.getId(),
                s.getNombre(),
                s.getDireccion()
        );
    }

    public static DetalleVentaDTO toDto(DetalleVenta d) {

        if(d == null) return null;

        return new DetalleVentaDTO(d.getId(),
                d.getProducto().getId(),
                d.getProducto().getNombre(),
                d.getCantidad(),
                d.getPrecioUnitario(),
                d.getSubtotal()
        );
    }

    public static VentaDTO toDto(Venta v) {

        if(v == null) return null;
        List<DetalleVentaDTO> detalles = v.getDetalle().stream().map(Mapper::toDto).toList();
        return new VentaDTO(v.getId(),
                v.getSucursal().getId(),
                detalles,
                v.getFecha(),
                v.getTotal()
        );
    }

    public static EstadisticasDTO toDto(Object[] o) {

        if(o == null) return null;

        String nombre = (String) o[0];
        Long cantidad = (Long) o[1];

        return new EstadisticasDTO(nombre,cantidad);
    }
}
