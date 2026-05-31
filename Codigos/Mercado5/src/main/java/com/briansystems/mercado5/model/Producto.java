package com.briansystems.mercado5.model;

import lombok.Data;

@Data // Con esto ya tenemos los getters, setters y el toString automático
public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;
}