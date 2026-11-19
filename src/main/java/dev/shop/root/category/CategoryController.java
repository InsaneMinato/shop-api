package dev.shop.root.category;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
class CategoryController {
    private final CategoryRepository categoryRepository;

    CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/categories")
    Iterable<Category> findAll() {
        return categoryRepository.findAll();
    }

    @PostMapping("/categories")
    ResponseEntity<Object> newCategory(@RequestBody Category newCategory) {
        if (categoryRepository.findByName(newCategory.getName()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Category already exists");
        }
        categoryRepository.save(newCategory);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/categories/{id}")
    ResponseEntity<Object> findCategory(@PathVariable long id) {
        Category cat = categoryRepository.findById(id);
        if (cat != null) {
            return ResponseEntity.ok().body(cat);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/categories/{id}")
    ResponseEntity<Object> updateCategory(@RequestBody Category newCategory, @PathVariable long id) {
        Category category = categoryRepository.findById(id);
        if (category != null) {
            category.setName(newCategory.getName());
            categoryRepository.save(category);
            return ResponseEntity.ok().body(category);
        }
        newCategory.setId(id);
        categoryRepository.save(newCategory);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @DeleteMapping("/categories/{id}")
    ResponseEntity<Object> deleteCategory(@PathVariable long id) {
        if(categoryRepository.findById(id) == null){
            return ResponseEntity.notFound().build();
        }
        categoryRepository.deleteById(id);
        return ResponseEntity.ok().build();    }
}
