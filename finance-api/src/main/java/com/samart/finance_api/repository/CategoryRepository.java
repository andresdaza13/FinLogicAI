package com.samart.finance_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.samart.finance_api.entity.Category;

import java.util.Optional;
public interface CategoryRepository extends JpaRepository<Category, Long> {

Optional<Category> findByName(String name);

}