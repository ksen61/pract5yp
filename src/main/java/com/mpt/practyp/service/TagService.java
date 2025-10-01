package com.mpt.practyp.service;

import com.mpt.practyp.model.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TagService {
    Page<Tag> findAll(boolean includeDeleted, Pageable pageable);
    Tag findById(Long id);
    Tag create(Tag tag);
    Tag update(Tag tag);
    void softDelete(Long id);
    void hardDelete(Long id);
    void restore(Long id);
    Page<Tag> search(String keyword, boolean includeDeleted, Pageable pageable);
}
