package com.example.productService.exceptions;

public class ProductNotFound extends RuntimeException{

    public ProductNotFound(){
        super();
    }

    public ProductNotFound(String message){
        super(message);
    }


}
