package com.mpt.practyp.service;

import com.mpt.practyp.model.Category;
import com.mpt.practyp.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository repository;

    @Override
    public Page<Category> findAll(boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findAll(pageable);
        else return repository.findByDeletedFalse(pageable);
    }

    @Override
    public Category findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Category create(Category category) {
        return repository.save(category);
    }

    @Override
    public Category update(Category category) {
        return repository.save(category);
    }

    @Override
    public void softDelete(Long id) {
        Category cat = repository.findById(id).orElseThrow();
        cat.setDeleted(true);
        repository.save(cat);
    }

    @Override
    public void hardDelete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void restore(Long id) {
        Category cat = repository.findById(id).orElseThrow();
        cat.setDeleted(false);
        repository.save(cat);
    }

    @Override
    public Page<Category> search(String keyword, boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findByNameContainingIgnoreCase(keyword, pageable);
        else return repository.findByNameContainingIgnoreCaseAndDeletedFalse(keyword, pageable);
    }
}
