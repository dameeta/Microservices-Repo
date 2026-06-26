package com.example.ecom_microservice.service;

import com.example.ecom_microservice.entity.Product;
import com.example.ecom_microservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    ProductRepository repository;

    public Product getProduct(Long id)
    {
        return repository.findById(id).orElse(null);
    }
}
