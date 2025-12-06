package com.royalspring.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TemplateApplication {

    static void main(String[] args) {
        SpringApplication.run(TemplateApplication.class, args);


        IO.println("""
                http://localhost:9000/api/usuarios
                
                http://localhost:9000/api/historial
                
                
                """);
    }

}
