package com.quickbite.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 订单项 - 订单中的每一个菜品
 * 设计说明：
 * - 这不是独立的实体类，而是嵌入在 Order 中的内嵌文档
 * - 保存了菜品的"快照数据"（名称、价格），而不只是引用
 * - 原因：即使后续菜品改价或删除，历史订单数据也不会变
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
    /**
     *菜品 ID(用于关联 MenuItem)
     */
    private String menuItemId;

    /**
     *菜品名称（下单时的快照）
     *即使后续菜品改名，历史订单显示的还是下单时的名称
     */
    private String name;

    /**
     *单价（下单时的快照）
     *即使后续菜品改价，历史订单显示的还是下单时的价格
     */
    private double price;

    /**
     *数量
     */
    private int quantity;

    /**
     *小计金额（price * quantity）
     *这个字段可以不存，但为了方便前端显示，计算后存储
     */
    private double subtotal; // 小计 = 单价 * 数量

    /**
     *便捷构造函数：自动计算小计
     */
    public OrderItem(String menuItemId, String name, double price, int quantity) {
        this.menuItemId = menuItemId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.subtotal = price * quantity;
    }
}
