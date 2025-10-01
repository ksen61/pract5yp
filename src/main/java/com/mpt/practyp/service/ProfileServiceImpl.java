package com.mpt.practyp.service;

import com.mpt.practyp.model.Profile;
import com.mpt.practyp.repository.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProfileServiceImpl implements ProfileService {

    @Autowired
    private ProfileRepository repository;

    @Override
    public Page<Profile> findAll(boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findAll(pageable);
        return repository.findByDeletedFalse(pageable);
    }

    @Override
    public Profile findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Profile create(Profile profile) {
        return repository.save(profile);
    }

    @Override
    public Profile update(Profile profile) {
        return repository.save(profile);
    }

    @Override
    public void softDelete(Long id) {
        Profile profile = repository.findById(id).orElseThrow();
        profile.setDeleted(true);
        repository.save(profile);
    }

    @Override
    public void hardDelete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void restore(Long id) {
        Profile profile = repository.findById(id).orElseThrow();
        profile.setDeleted(false);
        repository.save(profile);
    }

    @Override
    public Page<Profile> search(String keyword, boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findByAddressContainingIgnoreCase(keyword, pageable);
        return repository.findByAddressContainingIgnoreCaseAndDeletedFalse(keyword, pageable);
    }
}
