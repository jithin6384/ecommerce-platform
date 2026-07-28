package com.example.productService.dto;

import com.example.productService.model.Product;

public class UpdateProductResponseDTO extends CreateProductResponseDTO{

    public static UpdateProductResponseDTO fromProduct(Product product){
        UpdateProductResponseDTO productResponseDTO = new UpdateProductResponseDTO();

        productResponseDTO.setTitle(product.getTitle());
        productResponseDTO.setDescription(product.getDescription());
        productResponseDTO.setPrice(product.getPrice());
        productResponseDTO.setImageUrl(product.getImage_url());
        productResponseDTO.setCategory(product.getCategory().getName());

        return productResponseDTO;
    }
}
