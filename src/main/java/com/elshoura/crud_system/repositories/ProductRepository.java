package com.elshoura.crud_system.repositories;

import com.elshoura.crud_system.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {


    Optional<Product> findById(Long id);

    void deleteById(Long id);

}
