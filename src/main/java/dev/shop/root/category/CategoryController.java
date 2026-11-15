package dev.shop.root.category;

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
    Category newCategory(@RequestBody Category newCategory) {
        return categoryRepository.save(newCategory);
    }

    @GetMapping("/categories/{id}")
    Category findCategory(@PathVariable long id) {
        return categoryRepository.findById(id);
    }

    @PutMapping("/categories/{id}")
    Category updateCategory(@RequestBody Category newCategory, @PathVariable long id) {
        Category category = categoryRepository.findById(id);
        if (category != null) {
            category.setName(newCategory.getName());
            return categoryRepository.save(category);
        }

        newCategory.setId(id);
        return categoryRepository.save(newCategory);
    }

    @DeleteMapping("/categories/{id}")
    void deleteCategory(@PathVariable long id) {
        categoryRepository.deleteById(id);
    }
}
