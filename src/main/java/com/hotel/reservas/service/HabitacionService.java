package com.hotel.reservas.service;

import com.hotel.reservas.model.Habitacion;
import com.hotel.reservas.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HabitacionService {

    private final HotelRepository repository;

    public List<Habitacion> consultarDisponibilidad(LocalDate inicio, LocalDate fin) {
        // En una implementacion real chequeamos las fechas en las reservas.
        // Dado que solo usamos en memoria y disponible simple, filtramos por disponible.
        return repository.getAllHabitaciones().stream()
                .filter(Habitacion::isDisponible)
                .collect(Collectors.toList());
    }

    public Habitacion obtenerHabitacion(String id) {
        return repository.getHabitacion(id);
    }

    public boolean reservarHabitacion(String id) {
        Habitacion hab = repository.getHabitacion(id);
        if (hab != null && hab.isDisponible()) {
            hab.setDisponible(false);
            repository.saveHabitacion(hab);
            return true;
        }
        return false;
    }

    public void liberarHabitacion(String id) {
        Habitacion hab = repository.getHabitacion(id);
        if (hab != null) {
            hab.setDisponible(true);
            repository.saveHabitacion(hab);
        }
    }
}
