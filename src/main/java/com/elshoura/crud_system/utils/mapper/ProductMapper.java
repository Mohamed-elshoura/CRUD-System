package com.elshoura.crud_system.utils.mapper;

import com.elshoura.crud_system.model.dto.request.ProductRequest;
import com.elshoura.crud_system.model.dto.response.ProductResponse;
import com.elshoura.crud_system.model.entity.Product;

public class ProductMapper {

    public ProductMapper(){
        throw  new IllegalStateException("This class cannot be instantiated");
    }
    public static Product toProduct(ProductRequest productRequest){
      return   Product.builder()
              .productName(productRequest.productName())
              .description(productRequest.description())
              .expirationDate(productRequest.expirationDate())
              .productImage(productRequest.productImage())
              .manufacturer(productRequest.manufacturer())
              .price(productRequest.price())
              .availability(productRequest.availability())
              .build();
    }

    public static Product toProduct(ProductRequest productRequest,Long id){
        return   Product.builder()
                .id(id)
                .productName(productRequest.productName())
                .description(productRequest.description())
                .expirationDate(productRequest.expirationDate())
                .productImage(productRequest.productImage())
                .manufacturer(productRequest.manufacturer())
                .price(productRequest.price())
                .availability(productRequest.availability())
                .build();
    }

    public static ProductResponse toProductResponse(Product product){
        return   ProductResponse.builder()
                .productName(product.getProductName())
                .description(product.getDescription())
                .expirationDate(product.getExpirationDate())
                .productImage(product.getProductImage())
                .manufacturer(product.getManufacturer())
                .price(product.getPrice())
                .availability(product.getAvailability())
                .build();
    }

}
