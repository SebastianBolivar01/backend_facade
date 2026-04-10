package com.hotel.reservas.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Reserva {
    private String id;
    private String habitacionId;
    private String clienteNombre;
    private String clienteDocumento;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoReserva estado;
    
    @Builder.Default
    private List<ServicioAdicional> servicios = new ArrayList<>();
    private String llaveDigital;
}
