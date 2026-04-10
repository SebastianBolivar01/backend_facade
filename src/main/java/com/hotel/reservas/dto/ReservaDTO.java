package com.hotel.reservas.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservaDTO {
    private String habitacionId;
    private String clienteNombre;
    private String clienteDocumento;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
}
