package com.briansystems.mercado3;

import com.briansystems.mercado3.model.Producto; // Importamos tu nueva clase
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Mercado3Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Mercado3Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n--- BIENVENIDO A MERCADO3 --- \n");

        // Creando productos con el constructor de Lombok
        Producto prod1 = new Producto(1, "Refresco 600ml", 18.50, 50);
        Producto prod2 = new Producto(2, "Papas Fritas", 16.00, 30);
        Producto prod3 = new Producto(3, "Jabón de barra", 22.00, 15);

        prod2.setStock(25); // Probando el Setter de Lombok

        List<Producto> inventario = new ArrayList<>();
        inventario.add(prod1);
        inventario.add(prod2);
        inventario.add(prod3);

        // Imprimiendo usando el toString de Lombok
        for (Producto p : inventario) {
            System.out.println(p);
        }

        System.out.println("\n--- Programa ejecutado correctamente ---");
    }
}