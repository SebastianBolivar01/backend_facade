package com.hotel.reservas.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Habitacion {
    private String id;
    private String nombre;
    private TipoHabitacion tipo;
    private double precioBase;
    private boolean disponible;
    private String imagen;
    private String descripcion;
}
