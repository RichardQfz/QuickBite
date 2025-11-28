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
    private OrderStatus status;
    private double totalPrice;
    private Instant createdAt;
    private String tableNumber;
    private String notes;

    /**
     * 从 Order 实体转换为 DTO
     */
    public static OrderResponse from(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setItems(order.getItems());
        response.setTotalPrice(order.getTotalPrice());
        response.setStatus(order.getStatus());
        response.setTableNumber(order.getTableNumber());
        response.setNotes(order.getNotes());
        response.setCreatedAt(order.getCreatedAt());
        return response;
    }
}
