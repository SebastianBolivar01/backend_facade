package com.hotel.reservas.controller;

import com.hotel.reservas.dto.ReservaDTO;
import com.hotel.reservas.dto.ServicioRequestDTO;
import com.hotel.reservas.facade.HotelFacade;
import com.hotel.reservas.model.Factura;
import com.hotel.reservas.model.Habitacion;
import com.hotel.reservas.model.Reserva;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/hotel")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Simplificado para desarrollo, se puede ajustar en WebConfig
public class HotelController {

    private final HotelFacade hotelFacade;

    @GetMapping("/disponibilidad")
    public ResponseEntity<List<Habitacion>> getDisponibilidad(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(hotelFacade.consultarDisponibilidad(inicio, fin));
    }

    @PostMapping("/reservar")
    public ResponseEntity<Reserva> reservar(@RequestBody ReservaDTO reservaDTO) {
        try {
            return ResponseEntity.ok(hotelFacade.crearReserva(reservaDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/servicios/{reservaId}")
    public ResponseEntity<Reserva> agregarServicio(
            @PathVariable String reservaId,
            @RequestBody ServicioRequestDTO servicioDTO) {
        try {
            return ResponseEntity.ok(hotelFacade.agregarServicio(reservaId, servicioDTO.getTipoServicio()));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/checkin/{reservaId}")
    public ResponseEntity<Reserva> checkIn(@PathVariable String reservaId) {
        try {
            return ResponseEntity.ok(hotelFacade.realizarCheckIn(reservaId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/checkout/{reservaId}")
    public ResponseEntity<Factura> checkOut(@PathVariable String reservaId) {
        try {
            return ResponseEntity.ok(hotelFacade.realizarCheckOut(reservaId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/reserva/{reservaId}")
    public ResponseEntity<Reserva> getReserva(@PathVariable String reservaId) {
        Reserva reserva = hotelFacade.obtenerReserva(reservaId);
        if (reserva != null) {
            return ResponseEntity.ok(reserva);
        }
        return ResponseEntity.notFound().build();
    }
}
