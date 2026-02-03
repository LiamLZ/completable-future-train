package com.project.design.domain.entity;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author lijiabin
 * @version 1.0
 * @date 2026/2/3 15:43
 * @phone 15524322169
 */
@Data
public class Comment {

    private Long productId;

    private List<String> images;

    public Comment() {

        images=new ArrayList<>();

        images.add("https://picsum.photos/200/300");
        images.add("https://picsum.photos/200/300");
        images.add("https://picsum.photos/200/300");
        images.add("https://picsum.photos/200/300");
    }

}
