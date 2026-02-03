package com.project.design.domain.service;

import com.project.design.domain.entity.Comment;
import com.project.design.domain.entity.Product;
import com.project.design.domain.entity.Recommend;
import com.project.design.domain.entity.Stock;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

/**
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 15:05
 * @phone 15524322169
 */
@Component
public class ProductService {


    public Product getProductById(Long productId)  {
        Product product = new Product();
        product.setProductId(productId);
        product.setName("测试商品");
        product.setDescription("这是一个测试商品");
        product.setPrice(10.0);
        product.setImageUrl("https://picsum.photos/200/300");
        product.setCategory("测试");
        product.setStatus("正常");
        product.setCreateTime("2026-02-03 15:05:00");
        product.setUpdateTime("2026-02-03 15:05:00");

        try {
            Thread.sleep(1000);

        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return product;
    }


    public Recommend getRecommendProduct(Long productId) {
        Recommend recommend = new Recommend();
        recommend.setProductId(productId);
        recommend.setProductName("推荐商品");
        recommend.setProductDesc("这是一个好商品");



        try {
            Thread.sleep(1000);

        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return recommend;
     }


    public Stock getStockByProductId(Long productId)  {
        Stock stock = new Stock();
        stock.setProductId(productId);
        stock.setQuantity(100);


        try {
            Thread.sleep(1000);

        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return stock;
    }

    public Comment getCommentByProductId(Long productId)  {
        Comment comment = new Comment();
        comment.setProductId(productId);
        ArrayList<String> comments = new ArrayList<>();

        comments.add("这是一个好商品1");
        comments.add("这是一个好商品2");
        comments.add("这是一个好商品3");
        comments.add("这是一个好商品4");
        comment.setImages( comments);


        try {
            Thread.sleep(1000);

        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return comment;
    }






}
