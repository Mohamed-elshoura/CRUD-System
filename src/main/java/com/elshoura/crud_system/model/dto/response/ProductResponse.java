package com.elshoura.crud_system.model.dto.response;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;

@Builder
public record ProductResponse(
      String productName,
      String description,
      LocalDate expirationDate,
      String productImage,
      String manufacturer,
      BigDecimal price,
      String availability
) {
}
