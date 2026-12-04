package dev.shop.root.database;

import dev.shop.root.category.Category;
import dev.shop.root.category.CategoryRepository;
import dev.shop.root.product.Product;
import dev.shop.root.product.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class LoadDatabase {

    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository, CategoryRepository categoryRepository) {
        if(categoryRepository.count() == 0 && repository.count() == 0) {
            log.info("Database is empty. Preloading data...");
            return args -> {
                Category meubles, eclairage;
                log.info("Preloading " + (meubles = categoryRepository.save(new Category("Meubles"))));
                log.info("Preloading " + (eclairage = categoryRepository.save(new Category("Éclairage"))));
                log.info("Preloading " + repository.save(new Product("Meuble", 100, "Un meuble en bois", meubles, "https://example.com/meuble.jpg", 10)));
                log.info("Preloading " + repository.save(new Product("Chaise", 50, "Une chaise confortable", meubles, "https://example.com/chaise.jpg", 20)));
                log.info("Preloading " + repository.save(new Product("Table", 150, "Une table en verre", meubles, "https://example.com/table.jpg", 5)));
                log.info("Preloading " + repository.save(new Product ("Lampe", 30, "Une lampe design", eclairage, "https://example.com/lampe.jpg", 15)));
            };
        } else {
            log.info("Database already has data. Skipping preload.");
            return args -> {};
        }

    }
}
