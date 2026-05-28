package com.samart.finance_api.service;

import java.util.List;

import com.samart.finance_api.entity.Category;

public interface CategoryService {
    Category findByIdDCategory(Long id);

    Category saveCategory(Category category);

    List<Category> findAllCategories();
}
