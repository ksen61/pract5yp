package com.mpt.practyp.service;

import com.mpt.practyp.model.Category;
import com.mpt.practyp.model.Product;
import com.mpt.practyp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;
    @Autowired
    private CategoryService categoryService;

    @Override
    public Page<Product> findAll(Pageable pageable, boolean includeDeleted) {
        if (includeDeleted) {
            return repository.findAll(pageable);
        } else {
            return repository.findByDeletedFalse(pageable);
        }
    }

    @Override
    public Page<Product> searchByName(String name, Long categoryId, Pageable pageable, boolean includeDeleted) {
        if (includeDeleted) {
            if (categoryId != null) {
                Category cat = categoryService.findById(categoryId);
                return repository.findByNameContainingIgnoreCaseAndCategory(name, cat, pageable);
            } else {
                return repository.findByNameContainingIgnoreCase(name, pageable);
            }
        } else {
            if (categoryId != null) {
                Category cat = categoryService.findById(categoryId);
                return repository.findByNameContainingIgnoreCaseAndCategoryAndDeletedFalse(name, cat, pageable);
            } else {
                return repository.findByNameContainingIgnoreCaseAndDeletedFalse(name, pageable);
            }
        }
    }



    @Override
    public Product findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Product create(Product product) {
        return repository.save(product);
    }

    @Override
    public Product update(Product product) {
        return repository.save(product);
    }

    @Override
    public void softDelete(Long id) {
        Product product = repository.findById(id).orElseThrow();
        product.setDeleted(true);
        repository.save(product);
    }

    @Override
    public void hardDelete(Long id) {
        repository.deleteById(id);
    }
}
