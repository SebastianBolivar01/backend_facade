package com.hotel.reservas.facade;

import com.hotel.reservas.dto.ReservaDTO;
import com.hotel.reservas.model.*;
import com.hotel.reservas.repository.HotelRepository;
import com.hotel.reservas.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class HotelFacade {

    private final HabitacionService habitacionService;
    private final TarifaService tarifaService;
    private final ServicioAdicionalService servicioAdicionalService;
    private final FacturacionService facturacionService;
    private final AccesoService accesoService;
    private final HotelRepository repository;

    public List<Habitacion> consultarDisponibilidad(LocalDate inicio, LocalDate fin) {
        return habitacionService.consultarDisponibilidad(inicio, fin);
    }

    public Reserva crearReserva(ReservaDTO dto) {
        // Validar disponibilidad
        Habitacion hab = habitacionService.obtenerHabitacion(dto.getHabitacionId());
        if (hab == null || !hab.isDisponible()) {
            throw new RuntimeException("Habitación no disponible o no encontrada");
        }

        // Marcar como reservada
        habitacionService.reservarHabitacion(dto.getHabitacionId());

        // Crear objeto reserva
        Reserva reserva = Reserva.builder()
                .habitacionId(dto.getHabitacionId())
                .clienteNombre(dto.getClienteNombre())
                .clienteDocumento(dto.getClienteDocumento())
                .fechaInicio(dto.getFechaInicio())
                .fechaFin(dto.getFechaFin())
                .estado(EstadoReserva.PENDIENTE)
                .build();

        return repository.saveReserva(reserva);
    }

    public Reserva agregarServicio(String reservaId, TipoServicio tipo) {
        Reserva reserva = repository.getReserva(reservaId);
        if (reserva == null) {
            throw new RuntimeException("Reserva no encontrada");
        }
        
        servicioAdicionalService.agregarServicio(reserva, tipo);
        return repository.saveReserva(reserva);
    }

    public Reserva realizarCheckIn(String reservaId) {
        Reserva reserva = repository.getReserva(reservaId);
        if (reserva == null) {
            throw new RuntimeException("Reserva no encontrada");
        }

        reserva.setEstado(EstadoReserva.CHECK_IN);
        String llave = accesoService.generarLlaveDigital(reservaId);
        reserva.setLlaveDigital(llave);

        return repository.saveReserva(reserva);
    }

    public Factura realizarCheckOut(String reservaId) {
        Reserva reserva = repository.getReserva(reservaId);
        if (reserva == null) {
            throw new RuntimeException("Reserva no encontrada");
        }

        // Calcular costo de habitacion segun tarifa y temporada
        Habitacion hab = habitacionService.obtenerHabitacion(reserva.getHabitacionId());
        double costoAlojamiento = tarifaService.calcularPrecioTotal(hab, reserva.getFechaInicio(), reserva.getFechaFin());

        // Generar Factura
        Factura factura = facturacionService.generarFactura(reserva, costoAlojamiento);

        // Liberar habitación
        habitacionService.liberarHabitacion(reserva.getHabitacionId());
        
        // Actualizar estado
        reserva.setEstado(EstadoReserva.CHECK_OUT);
        repository.saveReserva(reserva);

        return factura;
    }

    public Reserva obtenerReserva(String id) {
        return repository.getReserva(id);
    }
}
