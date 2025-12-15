package com.elshoura.crud_system.errors.handler;

import com.elshoura.crud_system.errors.dto.response.ErrorResponse;
import com.elshoura.crud_system.errors.dto.response.GeneralResponse;
import com.elshoura.crud_system.utils.mapper.ValidationErrorMapper;
import org.postgresql.util.PSQLException;
import org.postgresql.util.ServerErrorMessage;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

import static com.elshoura.crud_system.utils.timming.TimeStamp.currentTimestampOfUtc;

@ControllerAdvice
public class ValidationُExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GeneralResponse<ErrorResponse>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        final List<ErrorResponse> errorResponse = e.getBindingResult()
                .getAllErrors()
                .stream()
                .map(ValidationErrorMapper::ValidationError)
                .toList();

        return new ResponseEntity(new GeneralResponse<>(200,errorResponse,currentTimestampOfUtc()), HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<GeneralResponse> handleDataIntegrityViolationException(DataIntegrityViolationException e){

        Throwable root = e.getRootCause();
        String detailMessage=e.getMessage();
        if (root instanceof PSQLException psqlEx) {

            String errorMessage = e.getRootCause() != null ? e.getRootCause().getMessage() : e.getMessage();

            ServerErrorMessage serverError = psqlEx.getServerErrorMessage();

            detailMessage = serverError != null ? serverError.getDetail() : psqlEx.getMessage();


        }
        return new ResponseEntity<>(new GeneralResponse<>(400,detailMessage , currentTimestampOfUtc()), HttpStatus.BAD_REQUEST);

    }
}
