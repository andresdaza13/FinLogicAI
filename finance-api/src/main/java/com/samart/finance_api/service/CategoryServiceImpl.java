package com.samart.finance_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.samart.finance_api.entity.Category;
import com.samart.finance_api.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {
  //inyecto el repository 
   /**
 *
 */
    private final CategoryRepository categoryRepository;
   
    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Override
    public Category findByIdDCategory(Long id) {
     return categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
     
    }

    @Override
    public Category saveCategory(Category category) {
        //validacion 
        if(category.getName() == null || category.getName().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> findAllCategories() {
      
        return categoryRepository.findAll();
    }

}