package com.mpt.practyp.service;

import com.mpt.practyp.model.Customer;
import com.mpt.practyp.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository repository;

    @Override
    public Page<Customer> findAll(boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) return repository.findAll(pageable);
        return repository.findByDeletedFalse(pageable);
    }

    @Override
    public Customer findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Customer create(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public Customer update(Customer customer) {
        return repository.save(customer);
    }

    @Override
    public void softDelete(Long id) {
        Customer customer = repository.findById(id).orElseThrow();
        customer.setDeleted(true);
        repository.save(customer);
    }

    @Override
    public void hardDelete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void restore(Long id) {
        Customer customer = repository.findById(id).orElseThrow();
        customer.setDeleted(false);
        repository.save(customer);
    }

    @Override
    public Page<Customer> search(String keyword, boolean includeDeleted, Pageable pageable) {
        if (includeDeleted) {
            return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(keyword, keyword, pageable);
        } else {
            return repository.findByFirstNameContainingIgnoreCaseAndDeletedFalse(keyword, pageable);
        }
    }
}
