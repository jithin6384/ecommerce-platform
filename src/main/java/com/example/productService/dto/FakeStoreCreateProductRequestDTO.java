package com.example.productService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreCreateProductRequestDTO {

    private String title;
    private double price;
    private String image;
    private String description;
    private String category;



}
