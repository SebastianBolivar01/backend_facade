package com.hotel.reservas.service;

import com.hotel.reservas.model.Habitacion;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.ChronoUnit;

@Service
public class TarifaService {

    public boolean esTemporadaAlta(LocalDate fecha) {
        Month mes = fecha.getMonth();
        // Mock simple: Junio, Julio, Agosto, Diciembre son temporada alta
        return mes == Month.JUNE || mes == Month.JULY || mes == Month.AUGUST || mes == Month.DECEMBER;
    }

    public double calcularPrecioTotal(Habitacion habitacion, LocalDate inicio, LocalDate fin) {
        long noches = ChronoUnit.DAYS.between(inicio, fin);
        if (noches <= 0) noches = 1; // Al menos 1 noche

        double base = habitacion.getPrecioBase();
        
        // Multiplicador temporada alta
        double multiplicador = esTemporadaAlta(inicio) ? 1.5 : 1.0;
        
        return base * multiplicador * noches;
    }
}
