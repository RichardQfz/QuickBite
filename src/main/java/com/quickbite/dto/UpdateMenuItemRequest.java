package com.quickbite.dto;

import lombok.Data;

/*
    price用Double（包装类），允许null，表示“不修改这个字段”
 */
@Data
public class UpdateMenuItemRequest {
    private String name; // 可选：修改菜品名称
    private String description; // 可选：修改描述
    private Double price; // 可选：修改价格
    private String category; // 可选：修改分类
    private String imageUrl; // 可选：修改图片
}
