package com.example.creatorstore.services;

import com.example.creatorstore.entities.Product;
import com.example.creatorstore.exceptions.ProductNotFoundException;
import com.example.creatorstore.repositories.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {


    private final ProductRepository productRepository;

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id,Product product) {
       Product existProduct =  productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
       existProduct.setName(product.getName());
       existProduct.setCategory(product.getCategory());
       existProduct.setPrice(product.getPrice());
       existProduct.setDescription(product.getDescription());
       existProduct.setStockQuantity(product.getStockQuantity());

       return productRepository.save(existProduct);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById( Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProductById(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }
}


