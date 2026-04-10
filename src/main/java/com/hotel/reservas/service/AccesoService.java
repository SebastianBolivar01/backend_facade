package com.hotel.reservas.service;

import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class AccesoService {
    public String generarLlaveDigital(String reservaId) {
        // En una app real esto podria guardar la llave asociada a la cerradura
        return "KEY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
