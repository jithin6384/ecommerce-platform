package com.example.productService.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FakeStoreUpdateProductRequestDTO  extends FakeStoreCreateProductRequestDTO{
    private Long id;
}
