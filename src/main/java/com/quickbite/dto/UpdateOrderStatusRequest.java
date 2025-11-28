package com.quickbite.dto;

import com.quickbite.model.OrderStatus;
import lombok.Data;

/**
 * 更新订单状态请求 DTO
 * 厨房系统调用 PATCH /kitchen/orders/{id}/status 实时发送的 JSON 数据
 * 示例：
 * {
 *     "newStatus": "PREPARING"
 * }
 */
@Data
public class UpdateOrderStatusRequest {
    /**
     * 新的订单状态
     * 可选值：PREPARING， COMPLETED
     */
    private OrderStatus newStatus;
}
