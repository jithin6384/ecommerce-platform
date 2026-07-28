package com.example.productService.dto;

import lombok.Getter;
import lombok.Setter;
import com.example.productService.model.Product;

@Getter
@Setter
public class CreateProductResponseDTO {
   private String title;
   private String description;
   private Double price;
   private String imageUrl;
   private String category;
   public static CreateProductResponseDTO fromProduct(Product product){
       CreateProductResponseDTO productResponseDTO = new CreateProductResponseDTO();

       productResponseDTO.setTitle(product.getTitle());
       productResponseDTO.setDescription(product.getDescription());
       productResponseDTO.setPrice(product.getPrice());
       productResponseDTO.setImageUrl(product.getImage_url());
       productResponseDTO.setCategory(product.getCategory().getName());

       return productResponseDTO;
   }
}
