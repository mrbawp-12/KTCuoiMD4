package com.ktramd4.service;

import com.ktramd4.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    Page<Product> findAll(Pageable pageable);

    Product findById(Integer id);

    Product save(Product product);

    void deleteById(Integer id);

    void deleteAllById(List<Integer> ids);

    Page<Product> search(String name, Double price, Integer categoryId, Pageable pageable);
}