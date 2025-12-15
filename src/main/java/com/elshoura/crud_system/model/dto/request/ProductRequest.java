package com.elshoura.crud_system.model.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ProductRequest(
@NotBlank
@Size(min = 3, max = 30,message ="ProductName must be between 3 and 30 characters" )
String productName ,
@NotBlank
@Size(min = 30, max =250 ,message ="description must be between 30 and 250 characters")
String description,
@NotNull
LocalDate expirationDate,
@NotBlank(message = "Enter product Image")
String productImage ,
@NotBlank
@Size(min = 3, max = 35,message ="manufacturer must be between 3 and 35 characters" )
String manufacturer,
@NotNull
@Min(value = 0 , message = "price must be Positive Value ")
BigDecimal price,
@NotBlank
@Pattern(regexp = "^(Available|Unavailable)$", message = "Availability must be Available or Unavailable in case sensitive")
String availability
) {

}
