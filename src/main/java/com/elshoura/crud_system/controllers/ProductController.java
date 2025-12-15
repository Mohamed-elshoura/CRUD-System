package com.elshoura.crud_system.controllers;

import com.elshoura.crud_system.model.dto.request.ProductRequest;
import com.elshoura.crud_system.model.dto.response.ProductResponse;
import com.elshoura.crud_system.model.entity.Product;
import com.elshoura.crud_system.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:63342")
@RequiredArgsConstructor
@RequestMapping("product")
public class ProductController {

private final ProductService productService;

@PostMapping("addProduct")
public void addProductApi(@Valid @RequestBody ProductRequest productRequest ) {

        productService.addProduct(productRequest);
    }

    @GetMapping("findById")
    public ProductResponse findById(@RequestParam Long id){
        return productService.findById(id);
    }
    @GetMapping("findAll")
    public List<Product> findAll(){
        return productService.findAll();
    }

    @DeleteMapping("deleteByID")
    public void deleteByID(@RequestParam Long id){
    productService.deleteById(id);
    }
    @PutMapping("upDate")
    public void updateProduct(@Valid @RequestBody ProductRequest productRequest,@RequestParam Long id){
        productService.updateProduct(productRequest,id);

    }

}
