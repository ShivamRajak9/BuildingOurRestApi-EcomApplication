package com.ecommerce.sbecome.service;

import com.ecommerce.sbecome.model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategorise();
    void  createCategory(Category category);
    String deleteCategory(Long id);

    Category updateCategory(Long id , Category category);
}
