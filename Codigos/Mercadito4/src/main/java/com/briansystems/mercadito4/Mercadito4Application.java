package com.briansystems.mercadito4;

import com.briansystems.mercadito4.model.Producto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Mercadito4Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Mercadito4Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n=================================");
        System.out.println("   --- SISTEMA MERCADITO 4 ---   ");
        System.out.println("=================================\n");

        // Creando productos usando el @Builder de Lombok
        Producto p1 = Producto.builder().id(101).nombre("Sabritas Clásicas").precio(17.00).stock(40).build();
        Producto p2 = Producto.builder().id(102).nombre("Coca Cola 2L").precio(35.50).stock(20).build();
        Producto p3 = Producto.builder().id(103).nombre("Galletas Chokis").precio(19.00).stock(5).build();

        List<Producto> inventario = new ArrayList<>();
        inventario.add(p1);
        inventario.add(p2);
        inventario.add(p3);

        System.out.println(">>> INVENTARIO INICIAL:");
        inventario.forEach(System.out::println); // <-- CORREGIDO

        System.out.println("\n>>> PROCESANDO VENTAS DEL DÍA...");
        p1.reducirStock(5);
        p2.reducirStock(2);
        p3.reducirStock(10); // Esto disparará la alerta de stock

        System.out.println("\n>>> INVENTARIO ACTUALIZADO:");
        inventario.forEach(System.out::println); // <-- CORREGIDO

        System.out.println("\n=================================");
        System.out.println("  Programa 4 ejecutado con éxito  ");
        System.out.println("=================================");
    }
}