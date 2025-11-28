package com.quickbite.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

/**
 * 订单实体类
 * 业务说明：
 * - 顾客下单后创建订单，状态为 PENDING
 * - 厨房接单后状态变为 PREPARING
 * - 制作完成后状态变为 COMPLETED
 * - 只有 PENDING 状态可以取消，变为CANCELLED
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orders")
public class Order {

    /**
     * 订单ID（MongoDB 自动生成）
     */
    @Id
    private String id;

    /**
     * 订单项列表
     * 每个订单项包含：菜品ID，名称，价格，数量，小计
     */
    private List<OrderItem> items;

    /**
     * 订单总价（所有订单的 subtotal 之和）
     * 虽然可以实时计算，但为了性能和数据一致性，我们存储这个值
     */
    private double totalPrice;

    /**
     * 订单状态
     * PENDING → PREPARING → COMPLETED
     *    ↓
     * CANCELLED (仅限 PENDING 状态)
     */
    private OrderStatus status;

    /**
     * 订单创建时间（使用 Instant 而不是 Date）
     * Instant 是 Java 8+ 的时间类型，更精确且线程安全
     */
    private Instant createdAt;

    /**
     * 桌号（可选）
     * 堂食时填写，外带时可以为空
     */
    private String tableNumber;

    /**
     * 订单更新时间(可选字段，后续扩展用)
     */
    private Instant updatedAt;

    /**
     * 备注（可选）
     * 例如：“不要辣”，“多加醋”
     */
    private String notes;
}
