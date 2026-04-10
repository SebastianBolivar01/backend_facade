package com.hotel.reservas.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Factura {
    private String id;
    private String reservaId;
    
    @Builder.Default
    private List<DetalleFactura> detalles = new ArrayList<>();
    
    private double total;
}
