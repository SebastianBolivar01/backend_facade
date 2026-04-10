package com.hotel.reservas.service;

import com.hotel.reservas.model.DetalleFactura;
import com.hotel.reservas.model.Factura;
import com.hotel.reservas.model.Reserva;
import com.hotel.reservas.model.ServicioAdicional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FacturacionService {

    public Factura generarFactura(Reserva reserva, double costoHabitacion) {
        Factura factura = new Factura();
        factura.setId(UUID.randomUUID().toString());
        factura.setReservaId(reserva.getId());

        // Concepto Habitacion
        factura.getDetalles().add(new DetalleFactura("Alojamiento (" + reserva.getHabitacionId() + ")", costoHabitacion));
        double total = costoHabitacion;

        // Concepto Servicios Extra
        for (ServicioAdicional s : reserva.getServicios()) {
            double costoServicio = s.getPrecio();
            // Nota: Podriamos calcular dias para el desayuno aca, pero asumo precio directo como requeria taller.
            factura.getDetalles().add(new DetalleFactura("Servicio: " + s.getTipo().name(), costoServicio));
            total += costoServicio;
        }

        factura.setTotal(total);
        return factura;
    }
}
