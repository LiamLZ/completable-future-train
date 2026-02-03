package com.project.design.domain.entity;

import lombok.Data;

/**
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 15:43
 * @phone 15524322169
 */
@Data
public class Stock {

    private Long productId;

    private Integer quantity;


    public Stock() {
        productId = 1L;
        quantity=200;

    }

}
