package com.example.product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.product.repo.ProductRepository;
import com.example.product.model.Product;
@SpringBootApplication
public class ProductServiceApplication {
    public static void main(String[] args) { SpringApplication.run(ProductServiceApplication.class, args); }
    @Bean
    CommandLineRunner init(ProductRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Product(null, "SKU-100", "Blue T-Shirt", "Comfortable cotton t-shirt", 120, 19.99));
                repo.save(new Product(null, "SKU-200", "Red Mug", "Ceramic mug", 50, 9.50));
            }
        };
    }
}
