package com.mayik.product_service.domain;

import java.math.BigDecimal;

public record Product(
        String id,
        String name,
        BigDecimal price,
        Integer stock
) {
    public boolean hasStock(Integer quantity) {
        return this.stock >= quantity;
    }
}
