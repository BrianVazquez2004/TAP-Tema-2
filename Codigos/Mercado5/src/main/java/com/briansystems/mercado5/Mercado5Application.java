package com.briansystems.mercado5;

import com.briansystems.mercado5.model.Producto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Mercado5Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Mercado5Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- PROGRAMA MERCADO 5 ---");

        // Creamos los productos de forma tradicional usando los Setters de Lombok
        Producto p1 = new Producto();
        p1.setId(501);
        p1.setNombre("Aceite de cocina 1L");
        p1.setPrecio(42.00);
        p1.setStock(15);

        Producto p2 = new Producto();
        p2.setId(502);
        p2.setNombre("Arroz Integral 1kg");
        p2.setPrecio(28.50);
        p2.setStock(20);

        Producto p3 = new Producto();
        p3.setId(503);
        p3.setNombre("Atún en agua");
        p3.setPrecio(19.00);
        p3.setStock(40);

        // Los metemos a la lista
        List<Producto> lista = new ArrayList<>();
        lista.add(p1);
        lista.add(p2);
        lista.add(p3);

        // Los imprimimos con un ciclo for normalito
        for (Producto prod : lista) {
            System.out.println(prod);
        }

        System.out.println("--- Fin del programa ---");
    }
}