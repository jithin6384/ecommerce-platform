package com.example.productService.service;

import com.example.productService.dto.*;
import com.example.productService.model.Category;
import com.example.productService.model.Product;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service("productServiceFakeStore")
public class ProductServiceFakeStoreIMpl implements ProductService {
    RestTemplate restTemplate;
    private final String URL = "https://fakestoreapi.com";
    public ProductServiceFakeStoreIMpl(RestTemplate restTemplate){
        this.restTemplate = restTemplate;
    }
    @Override
    public Product createProduct(Product product) {
        FakeStoreCreateProductRequestDTO request = new FakeStoreCreateProductRequestDTO();
        request.setTitle(product.getTitle());
        request.setCategory(product.getCategory().getName());
        request.setDescription(product.getDescription());
        request.setImage(product.getImage_url());
        request.setPrice(product.getPrice());

        FakeStoreCreateProductResponseDTO response =  restTemplate.postForObject(URL + "/products", request, FakeStoreCreateProductResponseDTO.class);
        System.out.println("response begins ....");
        System.out.println(response.getTitle());
        System.out.println(response.getImage());
        System.out.println("response ends ....");
      Product respProduct = new Product();
      respProduct.setId(response.getId());
      respProduct.setTitle(response.getTitle());

        Category category = new Category();
        category.setName(response.getCategory());
        respProduct.setCategory(category);
//      respProduct.setCategoryName(response.getCategory());
      respProduct.setPrice(response.getPrice());
      respProduct.setDescription(response.getDescription());
      respProduct.setImage_url(response.getImage());
        return respProduct;
    }
    @Override
    public Product getProduct(Long id) {
        FakeStoreGetProductResponseDTO getProduct = restTemplate.getForObject(URL + "/products/" + id, FakeStoreGetProductResponseDTO.class );
        Product resProduct =  new Product();
        resProduct.setTitle(getProduct.getTitle());
        resProduct.setPrice(getProduct.getPrice());
        resProduct.setImage_url(getProduct.getImage());
        resProduct.setDescription(getProduct.getDescription());
//        resProduct.setCategoryName(getProduct.getCategory());
        System.out.println("...Product Title.....");
        System.out.println(getProduct.getTitle());
        System.out.println("...Product Title2.....");
        return resProduct;
    }

    @Override
    public Product updateProduct(Product product, Long id) {
        FakeStoreUpdateProductRequestDTO request = new FakeStoreUpdateProductRequestDTO();
        request.setId(id);
//        request.setCategory(product.getCategoryName());
        request.setDescription(product.getDescription());
        request.setImage(product.getImage_url());
        request.setPrice(product.getPrice());

        ResponseEntity<FakeStoreUpdateProductResponseDTO> updateProductResponseDTO =  restTemplate.exchange(
                URL + "/products/" + id,
                HttpMethod.PUT,
                new HttpEntity<>(request),
                FakeStoreUpdateProductResponseDTO.class
        );

        FakeStoreUpdateProductResponseDTO response =   updateProductResponseDTO.getBody();

        Product respProduct = new Product();
        respProduct.setId(response.getId());
        respProduct.setTitle(response.getTitle());
//        respProduct.setCategoryName(response.getCategory());
        respProduct.setPrice(response.getPrice());
        respProduct.setDescription(response.getDescription());
        respProduct.setImage_url(response.getImage());

        return respProduct;
    }

    @Override
    public Product partialUpdateProduct(Product product, Long id) {
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        //
//        ParameterizedTypeReference
//        FakeStoreCreateProductResponseDTO[] responseArray = restTemplate.getForObject(URL + "/products", FakeStoreCreateProductResponseDTO[].class);
        List<FakeStoreCreateProductResponseDTO> getProducts = new ArrayList<>(List.of(getProductList()));
        List<Product> respProducts = new ArrayList<>();

         if(getProducts.size() > 0){
             for(FakeStoreCreateProductResponseDTO fakeStoreCreateProductResponseDTO: getProducts){
                 Product respProduct = new Product();
                 respProduct.setTitle(fakeStoreCreateProductResponseDTO.getTitle());
                       respProduct.setDescription(fakeStoreCreateProductResponseDTO.getDescription());
                       respProduct.setImage_url(fakeStoreCreateProductResponseDTO.getImage());
                       respProduct.setPrice(fakeStoreCreateProductResponseDTO.getPrice());
                 respProducts.add(respProduct);
             }
             return  respProducts;
         }
         return List.of();
//        if(responseArray != null && responseArray.length > 0){
//            System.out.println(responseArray[0].getTitle());
//            List<FakeStoreCreateProductResponseDTO> getProducts = new ArrayList<>(List.of(responseArray));
//
//           return getProducts.stream().map(element -> {
//                       Product respProduct = new Product();
//                       respProduct.setTitle(element.getTitle());
//                       respProduct.setDescription(element.getDescription());
//                       respProduct.setImage_url(element.getImage());
//                       respProduct.setPrice(element.getPrice());
////                CreateProductResponseDTO createProductResponseDTO = new CreateProductResponseDTO();
////                createProductResponseDTO.setTitle(element.getTitle());
////                createProductResponseDTO.setDescription(element.getDescription());
////                createProductResponseDTO.setImageUrl(element.getImage());
////                createProductResponseDTO.setPrice(element.getPrice());
//
//
////              return  createProductResponseDTO;
//
//               return respProduct;
//
//                    }
//
//            ).toList();
//
//        }else{
//            System.out.println("no results");
//        }

//        return List.of();
    }




    public FakeStoreCreateProductResponseDTO[] getProductList(){

        FakeStoreCreateProductResponseDTO[] response = restTemplate.getForObject(URL + "/products", FakeStoreCreateProductResponseDTO[].class);

        if(response != null && response.length > 0){
            return response;
        }else {
            response =  new FakeStoreCreateProductResponseDTO[]{};

            return response;
        }
    }

}
