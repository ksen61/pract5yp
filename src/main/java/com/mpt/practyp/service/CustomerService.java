package com.mpt.practyp.service;

import com.mpt.practyp.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {
    Page<Customer> findAll(boolean includeDeleted, Pageable pageable);
    Customer findById(Long id);
    Customer create(Customer customer);
    Customer update(Customer customer);
    void softDelete(Long id);
    void hardDelete(Long id);
    void restore(Long id);
    Page<Customer> search(String keyword, boolean includeDeleted, Pageable pageable);
}
