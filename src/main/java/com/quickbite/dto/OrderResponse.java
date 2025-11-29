package com.quickbite.dto;

import com.quickbite.model.Order;
import com.quickbite.model.OrderItem;
import com.quickbite.model.OrderStatus;

import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
public class OrderResponse {
    private String id;
    private List<OrderItem> items;
    private int itemCount;           // 订单总件数（便于 iPad 快速浏览）
    private OrderStatus status;
    private double totalPrice;
    private Instant createdAt;
    private Instant updatedAt;       // 更新时间（状态改变时间）
    private String tableNumber;
    private String notes;

    /**
     * 从 Order 实体转换为 DTO
     */
    public static OrderResponse from(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setItems(order.getItems());
        response.setItemCount(order.getItems() != null ? order.getItems().size() : 0);  // 计算订单件数
        response.setTotalPrice(order.getTotalPrice());
        response.setStatus(order.getStatus());
        response.setTableNumber(order.getTableNumber());
        response.setNotes(order.getNotes());
        response.setCreatedAt(order.getCreatedAt());
        response.setUpdatedAt(order.getUpdatedAt());  // 更新时间
        return response;
    }
}
