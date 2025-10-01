package com.mpt.practyp.service;

import com.mpt.practyp.model.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProfileService {
    Page<Profile> findAll(boolean includeDeleted, Pageable pageable);
    Profile findById(Long id);
    Profile create(Profile profile);
    Profile update(Profile profile);
    void softDelete(Long id);
    void hardDelete(Long id);
    void restore(Long id);
    Page<Profile> search(String keyword, boolean includeDeleted, Pageable pageable);
}
