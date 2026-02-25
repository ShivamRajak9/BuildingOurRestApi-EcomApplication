package com.ecommerce.sbecome.service;

import com.ecommerce.sbecome.model.Category;
import com.ecommerce.sbecome.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CategoryServiceImpl implements  CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    //List<Category> categoryList = new ArrayList<>();
    private Long id = 1l;

    @Override
    public List<Category> getAllCategorise() {
        //return categoryList;
        return  categoryRepository.findAll();
    }

    @Override
    public void createCategory(Category category) {
//        category.setCategoryId(id++);
//        categoryList.add(category);
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long id) {
        List<Category> categoryList  = categoryRepository.findAll();
        Category category = categoryList.stream()
                .filter(c -> c.getCategoryId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Is Not Found"));
        if (category == null) {
            return "Category Is Not Found ";
        }
        //categoryList.remove(category);
        categoryRepository.delete(category);
        return "Category with categoryId: " + id + " Deleted SuccessFully";
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        List<Category> categoryList  = categoryRepository.findAll();

        Optional<Category> optionalCategory = categoryList.stream()
                .filter(c -> c.getCategoryId().equals(id))
                .findFirst();
        if (optionalCategory.isPresent()) {
           // Category existingCategory = optionalCategory.get();
          // existingCategory.setCategoryName(category.getCategoryName());
          // return existingCategory;
            Category saveCategory = optionalCategory.get();
            saveCategory.setCategoryName(category.getCategoryName());
            categoryRepository.save(saveCategory);
            return saveCategory;
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resource Is Not Found");
        }
    }
}