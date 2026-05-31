package com.briansystems.mercado1;

import com.briansystems.mercado1.model.Producto;
import com.briansystems.mercado1.repositorio.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class Mercado1Application {

    public static void main(String[] args) {
        SpringApplication.run(Mercado1Application.class, args);
    }

    @Bean
    public CommandLineRunner probarBaseDeDatos(ProductoRepository repository) {
        return args -> {
            Producto prod = new Producto(null, "Refresco Coca Cola 600ml", 19.50, 30);
            repository.save(prod);

            List<Producto> todos = repository.findAll();
            todos.forEach(p -> System.out.println(p));
        };
    }
}