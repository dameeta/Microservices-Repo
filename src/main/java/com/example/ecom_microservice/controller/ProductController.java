package com.example.ecom_microservice.controller;

import com.example.ecom_microservice.entity.Product;
import com.example.ecom_microservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
@Autowired
ProductService productService;
@GetMapping("/{id}")
public Product getProduct(@PathVariable Long id)
{
    return productService.getProduct(id);

}
}
