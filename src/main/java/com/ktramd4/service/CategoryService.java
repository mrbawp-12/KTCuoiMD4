package com.ktramd4.service;

import com.ktramd4.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();

    Category findById(Integer id);
}