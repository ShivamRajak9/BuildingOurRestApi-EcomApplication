package com.ecommerce.sbecome.repositories;

import com.ecommerce.sbecome.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
