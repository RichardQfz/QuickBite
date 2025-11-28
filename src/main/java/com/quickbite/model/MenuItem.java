package com.quickbite.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data // 自动生成 getter、setter、toString()、equals()、hashCode() 方法
@NoArgsConstructor // 自动生成无参构造函数 public MenuItem() {}
@AllArgsConstructor // 自动生成包含所有字段的构造函数
@Document(collection = "menu_items") // 告诉 MongoDB 这个类对应数据库中的哪个"集合"（相当于 SQL 的表）
public class MenuItem {
    @Id // 标记这是主键（MongoDB 会自动生成唯一 ID
    private String id;

    private String name;
    private String description;
    private double price;
    private boolean available;
    private String category; // 食物分类， 如：“主食”，“饮料”，ect
    private String imageUrl; // 菜品图片链接
}
