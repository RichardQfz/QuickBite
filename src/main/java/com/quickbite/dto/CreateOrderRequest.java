package com.quickbite.dto;

import com.quickbite.model.OrderItem;
import lombok.Data;
import java.util.List;

/**
 * 创建订单请求 DTO
 * 前端调用 POST / orders 时发送的 JSON 数据
 */
@Data
public class CreateOrderRequest {
    /**
     * 订单项列表
     * 每一项包含：菜品 ID + 数量
     */
    private List<OrderItemDto> items;

    /**
     * 桌号（可选）
     * 堂食时填写，外带时为空
     */
    private String tableNumber;

    /**
     * 备注（可选）
     */
    private String notes;

    @Data
    public static class OrderItemDto {
        private String menuItemId; // 菜品 ID
        private int quantity;      // 数量
    }
}
