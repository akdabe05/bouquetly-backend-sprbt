package com.bouquetly.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BouquetlyBackendApplication {

    public static void main(String[] args) {
        // CACHE=1 environment variable check
        System.setProperty("CACHE", "1");
        System.out.println("CACHE=1 - Caching enabled for Bouquetly Backend");
        
        SpringApplication.run(BouquetlyBackendApplication.class, args);
    }
}