package com.quickbite.controller;

import com.quickbite.dto.OrderResponse;
import com.quickbite.dto.OrderStatsResponse;
import com.quickbite.model.Order;
import com.quickbite.model.OrderStatus;
import com.quickbite.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 老板后台系统控制器
 * 接口说明：
 * - GET /admin/orders 查询所有订单（支持按状态、时间范围筛选）
 * - PATCH /admin/orders/{id}/cancel 取消订单
 * - GET /admin/stats 统计数据
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private OrderService orderService;

    /**
     * 查询所有订单（支持筛选）
     * GET /admin/orders
     *
     * 可选参数：
     * - status: 按状态筛选（例如：?status=PENDING）
     * - startDate: 开始时间（ISO格式，例如：?startDate=2024-01-01T00:00:00Z）
     * - endDate: 结束时间（ISO格式，例如：?endDate=2024-12-31T23:59:59Z）
     *
     * 示例：
     * - GET /admin/orders （查询所有订单）
     * - GET /admin/orders?status=COMPLETED （查询已完成订单）
     * - GET /admin/orders?startDate=2024-01-01T00:00:00Z&endDate=2024-12-31T23:59:59Z （查询今年订单）
     */
    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders(
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant endDate) {

        List<Order> orders;

        // 根据不同的参数组合调用不同的查询方法
        if (status != null && startDate != null && endDate != null) {
            // 按状态和时间范围查询
            orders = orderService.getOrdersByStatusAndDateRange(status, startDate, endDate);
        } else if (status != null) {
            // 仅按状态查询
            orders = orderService.getOrdersByStatus(status);
        } else if (startDate != null && endDate != null) {
            // 仅按时间范围查询
            orders = orderService.getOrdersByDateRange(startDate, endDate);
        } else {
            // 查询所有订单
            orders = orderService.getAllOrders();
        }

        // 转换为 DTO 列表
        List<OrderResponse> responses = orders.stream()
                .map(OrderResponse::from)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    /**
     * 取消订单（只能取消 PENDING 状态的订单）
     * PATCH /admin/orders/{id}/cancel
     */
    @PatchMapping("/orders/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable String id) {
        // 调用 Service 取消订单
        Order cancelledOrder = orderService.cancelOrder(id);

        // 转换为 DTO 返回
        OrderResponse response = OrderResponse.from(cancelledOrder);

        return ResponseEntity.ok(response);
    }

    /**
     * 获取订单统计数据
     * GET /admin/stats
     *
     * 返回：
     * - 今日订单总数
     * - 今日总销售额
     * - 各状态订单数量
     * - 热门菜品排行
     */
    @GetMapping("/stats")
    public ResponseEntity<OrderStatsResponse> getOrderStats() {
        // 调用 Service 获取统计数据
        OrderStatsResponse stats = orderService.getOrderStats();

        return ResponseEntity.ok(stats);
    }
}
