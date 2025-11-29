package com.quickbite.controller;

import com.quickbite.dto.ApiResponse;
import com.quickbite.dto.OrderResponse;
import com.quickbite.dto.UpdateOrderStatusRequest;
import com.quickbite.model.Order;
import com.quickbite.model.OrderStatus;
import com.quickbite.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 厨房系统控制器
 * 接口说明：
 * - GET /kitchen/orders 查看待处理订单(PENDING 和 PREPARING)
 * - PATCH /kitchen/orders/{id}/status 更新订单状态
 */
@RestController
@RequestMapping("/kitchen")
public class KitchenController {

    @Autowired
    private OrderService orderService;

    /**
     * 查看待处理订单
     * GET /kitchen/orders
     * 返回所有 PENDING 和 PREPARING 状态的订单，按创建时间倒序排列
     */
    @GetMapping("/orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getPendingOrders() {
        // 调用 Service 查询 PENDING 和 PREPARING 状态的订单
        List<Order> orders = orderService.getOrdersByStatuses(Arrays.asList(OrderStatus.PENDING, OrderStatus.PREPARING));

        // 转换为 DTO 列表
        List<OrderResponse> responses = orders.stream().map(OrderResponse::from).collect(Collectors.toList());

        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    /**
     * 更新订单状态
     * PATCH /kitchen/orders/{id}/status
     * 请求体示例：
     * {
     *     "newStatus": "PREPARING"
     * }
     */
    @PatchMapping("/orders/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatus(@PathVariable String id, @RequestBody UpdateOrderStatusRequest request) {
        // 调用 Service 更新订单状态（注意：使用 getNewStatus()）
        Order updatedOrder = orderService.updateOrderStatus(id, request.getNewStatus());

        // 转换为 DTO 返回
        OrderResponse response = OrderResponse.from(updatedOrder);

        return ResponseEntity.ok(ApiResponse.success(response, "订单状态更新成功"));
    }
}
