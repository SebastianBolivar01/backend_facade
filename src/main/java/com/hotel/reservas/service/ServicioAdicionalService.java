package com.hotel.reservas.service;

import com.hotel.reservas.model.Reserva;
import com.hotel.reservas.model.ServicioAdicional;
import com.hotel.reservas.model.TipoServicio;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class ServicioAdicionalService {

    public double obtenerCosto(TipoServicio tipo) {
        switch (tipo) {
            case SPA: return 50.0;
            case DESAYUNO: return 15.0; // por dia en caso extendido, asumo fijo aca o en factura
            case TRASLADO: return 30.0;
            default: return 0.0;
        }
    }

    public void agregarServicio(Reserva reserva, TipoServicio tipo) {
        double costo = obtenerCosto(tipo);
        ServicioAdicional servicio = new ServicioAdicional(UUID.randomUUID().toString(), tipo, costo);
        reserva.getServicios().add(servicio);
    }
}
