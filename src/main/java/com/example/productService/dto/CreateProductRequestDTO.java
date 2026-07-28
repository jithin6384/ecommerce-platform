package com.example.productService.dto;

import com.example.productService.model.Category;
import lombok.Getter;
import lombok.Setter;
import com.example.productService.model.Product;

@Getter
@Setter
public class CreateProductRequestDTO {
    private String title;
    private String description;
    private Double price;
    private String image;
    private String categoryName;


    public Product toProduct(){
        Product product = new Product();
        product.setTitle(this.getTitle());
        product.setDescription(this.getDescription());
        product.setImage_url(this.getImage());
        product.setPrice(this.getPrice());
        Category category = new Category();
        category.setName(this.getCategoryName());
        product.setCategory(category);
//        product.setCategoryName(this.getCategoryName());
        return product;
    }
}
