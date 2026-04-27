package org.example.session15_b1;

import org.example.session15_b1.entity.Product;
import org.example.session15_b1.repsitory.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {

            if (repository.count() == 0) {

                repository.save(new Product(null, "Dell XPS 15", "Laptop", 32000000.0, 7));
                repository.save(new Product(null, "Asus ROG Strix", "Laptop", 28000000.0, 4));
                repository.save(new Product(null, "Google Pixel 7", "Phone", 15000000.0, 12));
                repository.save(new Product(null, "OnePlus 11", "Phone", 14000000.0, 0));
                repository.save(new Product(null, "Sony WH-1000XM5", "Headphone", 8000000.0, 15));
                repository.save(new Product(null, "Apple iPad Air", "Tablet", 18000000.0, 6));

                System.out.println(" Sample data inserted!");
            }
        };
    }
}
