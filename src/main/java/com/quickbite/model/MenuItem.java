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

    // 中文信息
    private String name;              // 菜品名称（中文）
    private String description;       // 描述（中文）
    private String category;          // 食物分类（中文），如："主食"，"饮料"

    // 英文信息（澳洲市场需要双语）
    private String nameEn;            // 菜品名称（英文）如："Kung Pao Chicken"
    private String descriptionEn;     // 描述（英文）
    private String categoryEn;        // 食物分类（英文）如："Main Course"

    // 价格和状态
    private double price;
    private boolean available;

    // 图片（多尺寸优化）
    private String imageUrl;          // 高清图片链接（用于详情页，iPad显示）
    private String thumbnailUrl;      // 缩略图链接（用于列表页，手机浏览器节省流量）
}
