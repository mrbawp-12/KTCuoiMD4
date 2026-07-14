package com.ktramd4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ktramd4.entity.Category;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}