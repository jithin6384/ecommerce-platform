package com.example.productService.service;

import com.example.productService.dto.CreateProductResponseDTO;
import com.example.productService.dto.FakeStoreCreateProductRequestDTO;
import com.example.productService.exceptions.ProductNotFound;
import com.example.productService.model.Category;
import com.example.productService.model.Product;
import com.example.productService.repository.CategoryRepository;
import com.example.productService.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("productServiceDB")
public class ProductServiceDBIMpl implements ProductService{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    ProductServiceDBIMpl(ProductRepository productRepository, CategoryRepository categoryRepository){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Product createProduct(Product product) {
      String categoryName = product.getCategory().getName();
        Optional<Category> category = categoryRepository.findByName(categoryName);
        Category saveCategory = null;
        if(category.isEmpty()){
             saveCategory = new Category();
             saveCategory.setName(categoryName);
             categoryRepository.save(saveCategory);
        }else{
            saveCategory = category.get();
        }
        product.setCategory(saveCategory);
      Product savedproduct = productRepository.save(product);
        return savedproduct;

    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products;
    }

    @Override
    public Product getProduct(Long id) {
        return null;
    }

    @Override
    public Product updateProduct(Product product, Long id) {
        return null;
    }

    @Override
    public Product partialUpdateProduct(Product product, Long id)  {
       Optional<Product> getProduct = productRepository.findById(id);

       if(getProduct.isEmpty()) {
           throw new ProductNotFound("product not found");
       }

       Product savedProduct = getProduct.get();
       if(product.getDescription() != null){
           savedProduct.setDescription(product.getDescription());
       }
        if(product.getPrice() != null){
            savedProduct.setPrice(product.getPrice());
        }
        if(product.getTitle() != null){
            savedProduct.setTitle(product.getTitle());
        }
        if(product.getCategory() != null){
//            String savedCategoryName = savedProduct.getCategory() != null ? (savedProduct.getCategory().getName() != null ? savedProduct.getCategory().getName() : null) : "savedCategory" ;
//            String productCategoryName = product.getCategory().getName() != null ? product.getCategory().getName() : "Apiproduct" ;

               Optional <Category> category = categoryRepository.findByName(product.getCategory().getName());
               if(category.isEmpty()){
                   Category newCategory = new Category();

                   newCategory.setName(product.getCategory().getName());
                   categoryRepository.save(newCategory);
                   savedProduct.setCategory(newCategory);
               }else{
                   savedProduct.setCategory(category.get());
               }

        }
        return productRepository.save(savedProduct);
    }


//    fetch('https://fakestoreapi.com/products', {
//        method: "POST",
//                headers: {
//            "Content-Type": "application/json"
//        },
//        body: JSON.stringify({
//                title: 'Test Product',
//                price: 13.5,
//                description: 'lorem ipsum set',
//                image: 'https://pravatar.cc',
//                category: 'electronic'
//    })
//    })
//            .then(res => res.json())
//            .then(json => console.log(json));

}
