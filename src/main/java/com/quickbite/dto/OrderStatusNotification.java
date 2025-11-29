package com.quickbite.dto;

import com.quickbite.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * 订单状态更新通知 DTO（WebSocket 推送消息）
 * 用途：当订单状态发生变化时，推送给所有客户端
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusNotification {
    /**
     * 通知类型：ORDER_STATUS_UPDATED（订单状态更新）
     */
    private String type;

    /**
     * 订单 ID
     */
    private String orderId;

    /**
     * 旧状态
     */
    private OrderStatus oldStatus;

    /**
     * 新状态
     */
    private OrderStatus newStatus;

    /**
     * 更新后的完整订单信息
     */
    private OrderResponse order;

    /**
     * 通知时间戳
     */
    private Instant timestamp;

    /**
     * 创建订单状态更新通知
     */
    public static OrderStatusNotification create(String orderId, OrderStatus oldStatus, OrderStatus newStatus, OrderResponse order) {
        return new OrderStatusNotification("ORDER_STATUS_UPDATED", orderId, oldStatus, newStatus, order, Instant.now());
    }
}
