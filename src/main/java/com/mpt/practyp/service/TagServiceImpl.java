package com.mpt.practyp.service;

import com.mpt.practyp.model.Tag;
import com.mpt.practyp.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TagServiceImpl implements TagService {

    @Autowired
    private TagRepository repository;

    @Override
    public Page<Tag> findAll(boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findAll(pageable);
        return repository.findByDeletedFalse(pageable);
    }

    @Override
    public Tag findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Tag create(Tag tag) {
        return repository.save(tag);
    }

    @Override
    public Tag update(Tag tag) {
        return repository.save(tag);
    }

    @Override
    public void softDelete(Long id) {
        Tag tag = repository.findById(id).orElseThrow();
        tag.setDeleted(true);
        repository.save(tag);
    }

    @Override
    public void hardDelete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void restore(Long id) {
        Tag tag = repository.findById(id).orElseThrow();
        tag.setDeleted(false);
        repository.save(tag);
    }

    @Override
    public Page<Tag> search(String keyword, boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findByNameContainingIgnoreCase(keyword, pageable);
        return repository.findByNameContainingIgnoreCaseAndDeletedFalse(keyword, pageable);
    }
}
