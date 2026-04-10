package com.hotel.reservas.repository;

import com.hotel.reservas.model.Habitacion;
import com.hotel.reservas.model.Reserva;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class HotelRepository {
    
    private final Map<String, Habitacion> habitaciones = new HashMap<>();
    private final Map<String, Reserva> reservas = new HashMap<>();
    
    public HotelRepository() {
        // Initialize 15 rooms
        // 5 Standard (Sencilla), 5 Deluxe (Doble), 5 Suite
        for (int i = 1; i <= 5; i++) {
            habitaciones.put("S" + i, new Habitacion("S" + i, "Sencilla " + i, com.hotel.reservas.model.TipoHabitacion.SENCILLA, 100.0, true, "", "Habitación sencilla"));
            habitaciones.put("D" + i, new Habitacion("D" + i, "Doble " + i, com.hotel.reservas.model.TipoHabitacion.DOBLE, 150.0, true, "", "Habitación doble"));
            habitaciones.put("ST" + i, new Habitacion("ST" + i, "Suite " + i, com.hotel.reservas.model.TipoHabitacion.SUITE, 250.0, true, "", "Suite de lujo"));
        }
    }

    public List<Habitacion> getAllHabitaciones() {
        return new ArrayList<>(habitaciones.values());
    }

    public Habitacion getHabitacion(String id) {
        return habitaciones.get(id);
    }
    
    public void saveHabitacion(Habitacion habitacion) {
        habitaciones.put(habitacion.getId(), habitacion);
    }

    public Reserva saveReserva(Reserva reserva) {
        if (reserva.getId() == null) {
            reserva.setId(java.util.UUID.randomUUID().toString());
        }
        reservas.put(reserva.getId(), reserva);
        return reserva;
    }

    public Reserva getReserva(String id) {
        return reservas.get(id);
    }
}
