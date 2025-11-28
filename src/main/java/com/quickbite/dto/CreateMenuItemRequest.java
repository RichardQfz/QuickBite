package com.quickbite.dto;

import lombok.Data;

/*
    没有id字段，这个由mongoDB自动生成
    没有available字段，新品默认上架
 */
@Data // 自动生成 getter/setter，前端传来的JSON会自动映射到这个类
public class CreateMenuItemRequest {
    private String name; // 必填：菜品名
    private String description; // 可选：菜品描述
    private double price; // 必填：价格
    private String category; // 可选：分类
    private String imageUrl; // 可选：图片链接
}
