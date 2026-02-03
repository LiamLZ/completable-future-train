package com.project.design.domain.entity;

import lombok.Data;

/**
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 15:44
 * @phone 15524322169
 */
@Data
public class Recommend {

    private Long productId;
    private String productName;
    private String productDesc;

    public Recommend() {
        this.productId = 1L;
        this.productName = "推荐产品";
        this.productDesc = "这是一个好的产品";
    }
}
