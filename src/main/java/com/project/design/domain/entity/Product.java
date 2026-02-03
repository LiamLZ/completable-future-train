package com.project.design.domain.entity;

import lombok.Data;

import javax.xml.stream.events.Comment;

/**
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 15:43
 * @phone 15524322169
 */
@Data
public class Product {

    private Long productId;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private String category;
    private String status;
    private String createTime;
    private String updateTime;
    private String deleteTime;
    private String deleteFlag;
    private String version;
    private String createUser;
    private String updateUser;
    private String deleteUser;
    private String tenantId;
    private String tenantName;





}
