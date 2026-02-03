package com.project.design.domain.aggregate;

import com.project.design.domain.entity.Comment;
import com.project.design.domain.entity.Product;
import com.project.design.domain.entity.Recommend;
import com.project.design.domain.entity.Stock;
import lombok.Data;

/**
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 16:08
 * @phone 15524322169
 */
@Data
public class ProductInfoAggregate {

    private Long productId;

    private Product product;


    private Comment comment;

    private Stock stock;


    private Recommend recommend;

}
