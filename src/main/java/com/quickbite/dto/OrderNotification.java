package com.quickbite.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * 订单通知 DTO（WebSocket 推送消息）
 * 用途：当有新订单创建时，推送给所有厨房客户端
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderNotification {
    /**
     * 通知类型：NEW_ORDER（新订单）
     */
    private String type;

    /**
     * 订单详情（完整的订单信息）
     */
    private OrderResponse order;

    /**
     * 通知时间戳
     */
    private Instant timestamp;

    /**
     * 创建新订单通知
     */
    public static OrderNotification newOrder(OrderResponse order) {
        return new OrderNotification("NEW_ORDER", order, Instant.now());
    }
}
