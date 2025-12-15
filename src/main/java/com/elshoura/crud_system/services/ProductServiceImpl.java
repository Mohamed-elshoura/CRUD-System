package com.elshoura.crud_system.services;

import com.elshoura.crud_system.errors.exception.ProductNotFoundException;
import com.elshoura.crud_system.model.dto.request.ProductRequest;
import com.elshoura.crud_system.model.dto.response.ProductResponse;
import com.elshoura.crud_system.model.entity.Product;
import com.elshoura.crud_system.repositories.ProductRepository;
import com.elshoura.crud_system.utils.mapper.ProductMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.elshoura.crud_system.utils.mapper.ProductMapper.toProduct;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    @Override
    @Transactional
   public void addProduct(ProductRequest productRequest){

        Product product = toProduct(productRequest);

        productRepository.save(product);
    }
    @Override
    @Transactional
   public ProductResponse findById(Long id){

        ProductResponse productResponse = productRepository.findById(id)
                .map(ProductMapper::toProductResponse)
                .orElseThrow(()-> new ProductNotFoundException("Product not found"));

        log.info("product found with id:{} ",productResponse);

        return productResponse;

   }
    @Override
    @Transactional
    public List<Product> findAll(){
    return productRepository.findAll();
   }
    @Override
    @Transactional
    public void deleteById(Long id){

        productRepository.deleteById(id);
    }
    public void updateProduct(ProductRequest productRequest,Long id){
        Product foundProduct = productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFoundException("Product not found"));

        Product updateProduct = toProduct(productRequest);
        updateProduct.setId(id);
        productRepository.save(updateProduct);

    }

}
