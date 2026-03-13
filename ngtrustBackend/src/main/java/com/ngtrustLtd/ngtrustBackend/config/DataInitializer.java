package com.ngtrustLtd.ngtrustBackend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ngtrustLtd.ngtrustBackend.model.Product;
import com.ngtrustLtd.ngtrustBackend.repository.ProductRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    public void run(String... args) throws Exception {
        // Check if products already exist, if not, create them
        if (productRepository.count() == 0) {
            // Product 1: Chairs
            Product chairs = new Product();
            chairs.setName("Chairs");
            chairs.setCategory("Furniture");
            chairs.setDescription("High-quality chairs for events");
            chairs.setPrice(5.0);
            productRepository.save(chairs);

            // Product 2: Tents
            Product tents = new Product();
            tents.setName("Tents");
            tents.setCategory("Shelter");
            tents.setDescription("Large event tents");
            tents.setPrice(100.0);
            productRepository.save(tents);

            // Product 3: Tables
            Product tables = new Product();
            tables.setName("Tables");
            tables.setCategory("Furniture");
            tables.setDescription("Event tables in various sizes");
            tables.setPrice(10.0);
            productRepository.save(tables);

            // Product 4: Lamps
            Product lamps = new Product();
            lamps.setName("Lamps");
            lamps.setCategory("Lighting");
            lamps.setDescription("Decorative lighting for events");
            lamps.setPrice(15.0);
            productRepository.save(lamps);

            // Product 5: Flowers
            Product flowers = new Product();
            flowers.setName("Flowers");
            flowers.setCategory("Decoration");
            flowers.setDescription("Fresh flower arrangements");
            flowers.setPrice(20.0);
            productRepository.save(flowers);

            System.out.println("Database initialized with 5 products: Chairs, Tents, Tables, Lamps, Flowers");
        } else {
            System.out.println("Products already exist in database. Skipping initialization.");
        }
    }
}
