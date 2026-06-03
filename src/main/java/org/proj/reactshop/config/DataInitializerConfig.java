package org.proj.reactshop.config;

import org.proj.reactshop.model.Product;
import org.proj.reactshop.repository.ProductRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializerConfig {
    @Bean
    public ApplicationRunner productInitializer(ProductRepository productRepository) {
        // Создать несколько тестовых продуктов
        return args -> {
            if (productRepository.count() == 0) {

                List<Product> products = List.of(
                        new Product("Футболка Cartoon Astronaut", "Adidas", new BigDecimal("3178.00"), 50,
                                "Супер крутая футболка с космонавтом-мультяшкой", "images/products/f1.jpg", null),
                        new Product("Винтажная футболка Band", "Nike", new BigDecimal("4010.99"), 60,
                                "Классическая винтажная рок-футболка", "images/products/f2.jpg", null),
                        new Product("Минималистичная белая футболка", "Zara", new BigDecimal("2610.99"), 100,
                                "Чистая минималистичная хлопковая футболка белого цвета", "images/products/f3.jpg", null),
                        new Product("Футболка с графическим принтом", "H&M", new BigDecimal("2205.99"), 80,
                                "Модная футболка с графическим принтом", "images/products/f4.jpg", null),
                        new Product("Полосатая хлопковая футболка", "Uniqlo", new BigDecimal("3150.00"), 70,
                                "Удобная полосатая хлопковая футболка", "images/products/f5.jpg", null),
                        new Product("Оверсайз футболка Streetwear", "Supreme", new BigDecimal("4450.00"), 40,
                                "Смелая оверсайз футболка в стиле streetwear", "images/products/f6.jpg", null),
                        new Product("Эко-дружественная органическая футболка", "Patagonia", new BigDecimal("4950.00"), 55,
                                "Устойчивая футболка из органического хлопка", "images/products/f9.jpg", null),
                        new Product("Ретро спортивная футболка", "Puma", new BigDecimal("3700.00"), 65,
                                "Ретро винтажная спортивная футболка", "images/products/f8.jpg", null)
                );

                productRepository.saveAll(products);
            }
        };
    }
}