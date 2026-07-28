package com.example.productService.service;

import com.example.productService.dto.CreateProductResponseDTO;
import com.example.productService.model.Product;

import java.util.List;

public interface ProductService {
   public Product createProduct(Product product);

    List<Product> getAllProducts();

    Product getProduct(Long id);

    Product updateProduct(Product product, Long id);

    Product partialUpdateProduct(Product product, Long id);
}
