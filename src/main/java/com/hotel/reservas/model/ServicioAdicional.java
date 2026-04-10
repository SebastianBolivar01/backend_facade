package com.hotel.reservas.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServicioAdicional {
    private String id;
    private TipoServicio tipo;
    private double precio;
}
