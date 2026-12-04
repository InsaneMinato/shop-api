package dev.shop.root.product;

import dev.shop.notFound.NotFoundException;
import dev.shop.root.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
class ProductController {
    private final ProductRepository productRepository;

    ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    List<Product> findAll() {
        return (List<Product>) productRepository.findAll();
    }

    @PostMapping("/products")
    ResponseEntity<Object> newProduct(@RequestBody Product newProduct) {
        if (productRepository.findByName(newProduct.getName()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Product already exists");
        }
        productRepository.save(newProduct);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/products/{id}")
    ResponseEntity<Object> findProduct(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            return ResponseEntity.ok().body(product);
        } else {
            return ResponseEntity.notFound().build();
        }    }

    @PutMapping("/products/{id}")
    ResponseEntity<Object> updateProduct(@RequestBody Product newProduct, @PathVariable Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            product.setName(newProduct.getName());
            product.setDescription(newProduct.getDescription());
            product.setPrice(newProduct.getPrice());
            productRepository.save(product);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/products/{id}")
    ResponseEntity<Object> deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}