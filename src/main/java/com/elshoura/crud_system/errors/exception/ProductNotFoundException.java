package com.elshoura.crud_system.errors.exception;

import lombok.Value;

@Value
public class ProductNotFoundException extends RuntimeException{
      int code=1000;
      String message="Product Not Found";
      String description;

    public ProductNotFoundException( String description) {
        super(description);
        this.description = description;
    }
}
