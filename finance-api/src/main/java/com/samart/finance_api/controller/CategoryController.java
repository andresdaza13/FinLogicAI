package com.samart.finance_api.controller;


import java.util.List;
import com.samart.finance_api.service.CategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.samart.finance_api.entity.Category;


import org.springframework.web.bind.annotation.RequestBody;
@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

@PostMapping
public Category create(@RequestBody Category category) {
    System.out.println("NAME: " + category.getName());
    return categoryService.saveCategory(category);
}

    @GetMapping
    public List<Category> getAll() {
        return categoryService.findAllCategories();
    }
}