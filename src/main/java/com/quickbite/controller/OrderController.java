package com.quickbite.controller;

import com.quickbite.dto.ApiResponse;
import com.quickbite.dto.CreateOrderRequest;
import com.quickbite.dto.OrderResponse;
import com.quickbite.model.Order;
import com.quickbite.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

/**
 * 订单控制器 - 前台点单系统
 * 接口说明：
 * - POST / orders 创建订单（点单）
 * - GET / orders/{id} 查询订单详情
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 创建订单（点单）
     * 前端发送 JSON：
     * {
     *   "items": [
     *     {"menuItemId": "item1", "quantity": 2},
     *     {"menuItemId": "item2", "quantity": 1}
     *   ],
     *   "tableNumber": "A01",
     *   "notes": "不要辣"
     * }
     */
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@RequestBody CreateOrderRequest request) {
        // 将 CreateOrderRequest 转换为 Service 需要的格式
        List<OrderService.OrderItemRequest> serviceItems = new ArrayList<>();
        for(CreateOrderRequest.OrderItemDto dto : request.getItems()) {
            OrderService.OrderItemRequest serviceItem = new OrderService.OrderItemRequest();
            serviceItem.setMenuItemId(dto.getMenuItemId());
            serviceItem.setQuantity(dto.getQuantity());
            serviceItems.add(serviceItem);
        }

        // 调用 Service 创建订单
        Order order = orderService.createOrder(serviceItems, request.getTableNumber(), request.getNotes());

        // 转换为 DTO 返回
        OrderResponse response = OrderResponse.from(order);

        // 返回 201 Created 状态码 + 统一响应格式
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "订单创建成功"));
    }

    /**
     * 查询订单详情
     * GET /orders/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder(@PathVariable String id) {
        Order order = orderService.getOrderById(id);
        OrderResponse response = OrderResponse.from(order);
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
