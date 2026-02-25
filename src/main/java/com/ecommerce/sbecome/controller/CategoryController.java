package com.ecommerce.sbecome.controller;

import com.ecommerce.sbecome.model.Category;
import com.ecommerce.sbecome.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("/api")
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    //@GetMapping("/public/categories")
    @RequestMapping(value = "/public/categories" ,method= RequestMethod.GET)
    public ResponseEntity<List<Category>> getCategoryList() {
        List<Category> allCategorise = categoryService.getAllCategorise();
        return new ResponseEntity<>(allCategorise , HttpStatus.OK) ;
    }

    @PostMapping("/public/categories")
    public ResponseEntity<String> createCategory(@RequestBody Category category){
        categoryService.createCategory(category);
        return  new ResponseEntity<>("Category List Added" , HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/categories/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id){
        try{
            String status = categoryService.deleteCategory(id);
            // return new ResponseEntity<>(status , HttpStatus.OK);
            // return ResponseEntity.ok(status);
            return  ResponseEntity.status(HttpStatus.OK).body(status);
        }catch (ResponseStatusException e){
            return  new ResponseEntity<>(e.getReason() , e.getStatusCode());
        }
    }
    @PutMapping("/admin/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@PathVariable Long categoryId , @RequestBody Category category){
        try{
            Category updateCategory = categoryService.updateCategory(categoryId , category);
            return new ResponseEntity<>("Category with Category ID: " + categoryId , HttpStatus.OK);
            // return ResponseEntity.ok(status);
            //return  ResponseEntity.status(HttpStatus.OK).body(status);
        }catch (ResponseStatusException e){
            return  new ResponseEntity<>(e.getReason() , e.getStatusCode());
        }
    }

}
