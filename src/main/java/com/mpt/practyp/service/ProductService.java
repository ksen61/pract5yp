package com.mpt.practyp.service;

import com.mpt.practyp.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ProductService {
    Page<Product> findAll(Pageable pageable, boolean includeDeleted);
    Page<Product> searchByName(String name, Long categoryId, Pageable pageable, boolean includeDeleted);
    Product findById(Long id);
    Product create(Product product);
    Product update(Product product);
    void softDelete(Long id);
    void hardDelete(Long id);
}

