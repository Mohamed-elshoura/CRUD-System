package com.elshoura.crud_system.errors.handler;

import com.elshoura.crud_system.errors.dto.response.ErrorDetails;
import com.elshoura.crud_system.errors.dto.response.ErrorResponse;
import com.elshoura.crud_system.errors.exception.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import static com.elshoura.crud_system.utils.timming.TimeStamp.currentTimestampOfUtc;

@ControllerAdvice
public class ProductNotFoundHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDetails> productNotFoundHandler(ProductNotFoundException e){
        ErrorDetails errorDetails= new ErrorDetails
                (e.getCode(), e.getMessage(), e.getDescription(), currentTimestampOfUtc());

        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

}
