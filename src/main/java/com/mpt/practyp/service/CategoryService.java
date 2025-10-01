package com.mpt.practyp.service;

import com.mpt.practyp.model.Category;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<Category> findAll(boolean includeDeleted, Pageable pageable);
    Category findById(Long id);
    Category create(Category category);
    Category update(Category category);
    void softDelete(Long id);
    void hardDelete(Long id);
    void restore(Long id);
    Page<Category> search(String keyword, boolean includeDeleted, Pageable pageable);
}
