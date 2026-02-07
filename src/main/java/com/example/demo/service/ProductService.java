package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.repo.ProductRepository;



@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ADMIN
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // ADMIN
    public Product updateProduct(Long id, Product updatedProduct) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        updatedProduct.setId(product.getId());
        return productRepository.save(updatedProduct);
    }

    // ADMIN
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // USER + ADMIN
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> getTrending() {
        return productRepository.findByIsTrendingTrue();
    }

    public List<Product> getTopSelling() {
        return productRepository.findByIsTopSellingTrue();
    }
}


