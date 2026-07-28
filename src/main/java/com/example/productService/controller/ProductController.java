package com.example.productService.controller;

import com.example.productService.dto.CreateProductRequestDTO;
import com.example.productService.dto.CreateProductResponseDTO;
import com.example.productService.dto.UpdateProductRequestDTO;
import com.example.productService.dto.UpdateProductResponseDTO;
import com.example.productService.model.Product;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;
import com.example.productService.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    ProductService productService;


    public ProductController(  @Qualifier("productServiceDB")
            ProductService productService){
        this.productService = productService;
    }

    @PostMapping("")
    public CreateProductResponseDTO createProduct(@RequestBody CreateProductRequestDTO createProductRequestDTO){
        System.out.println("........here...........");
        System.out.println(createProductRequestDTO.getImage());
        Product product = productService.createProduct(
                createProductRequestDTO.toProduct()
        );
       if(product != null){
           return CreateProductResponseDTO.fromProduct(product);
       }else {
           return null;
       }

    }

    @GetMapping("")
    public List<CreateProductResponseDTO> getAllProducts(){
        System.out.println("...get....");
        List<Product> productLists = productService.getAllProducts();
        if(productLists != null && productLists.size() > 0){
           return productLists.stream().map(element -> {
               return CreateProductResponseDTO.fromProduct(element);
            }).toList();

        }
        return null;
    }

    @GetMapping("/{id}")
    public CreateProductResponseDTO getSingleProduct(@PathVariable("id") Long id){
       Product product = productService.getProduct(id);
        return (product != null) ?  CreateProductResponseDTO.fromProduct(product) : null;
    }

    @PatchMapping("/{id}")
    public UpdateProductResponseDTO partialUpdate(@RequestBody UpdateProductRequestDTO updateProductRequestDTO, @PathVariable("id") Long id ){

        Product product = productService.partialUpdateProduct(
                updateProductRequestDTO.toProduct(), id
        );
        return UpdateProductResponseDTO.fromProduct(product);

    }

    @PutMapping("/{id}")
    public UpdateProductResponseDTO updateProduct(@RequestBody UpdateProductRequestDTO updateProductRequestDTO, @PathVariable("id") Long id){
        Product product = productService.updateProduct(
                updateProductRequestDTO.toProduct(), id
        );
        if(product != null){
            return UpdateProductResponseDTO.fromProduct(product);
        }
        return null;
    }

    @DeleteMapping("products/{id}")
    public void deleteProducts(){

    }
//
//    @RequestMapping(name="Jithin", value ="/products")
//    public String magic(){
//        return "magic";
//    }
}
