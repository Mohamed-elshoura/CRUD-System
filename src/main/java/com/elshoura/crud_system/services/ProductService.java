package com.elshoura.crud_system.services;


import com.elshoura.crud_system.model.dto.request.ProductRequest;
import com.elshoura.crud_system.model.dto.response.ProductResponse;
import com.elshoura.crud_system.model.entity.Product;

import java.util.List;

public interface ProductService {

    void addProduct(ProductRequest productRequest);

    ProductResponse findById(Long id);

    List<Product> findAll();

    void deleteById(Long id);

    void updateProduct(ProductRequest productRequest,Long id);

}
