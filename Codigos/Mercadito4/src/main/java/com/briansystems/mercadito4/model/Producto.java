package com.briansystems.mercadito4.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    public void reducirStock(int cantidad) {
        if (this.stock >= cantidad) {
            this.stock -= cantidad;
        } else {
            System.out.println("¡Alerta! No hay suficiente stock de: " + this.nombre);
        }
    }
}