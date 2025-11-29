package com.quickbite.service;

import com.quickbite.dto.OrderNotification;
import com.quickbite.dto.OrderResponse;
import com.quickbite.dto.OrderStatsResponse;
import com.quickbite.dto.OrderStatusNotification;
import com.quickbite.model.MenuItem;
import com.quickbite.model.Order;
import com.quickbite.model.OrderItem;
import com.quickbite.model.OrderStatus;
import com.quickbite.repository.MenuItemRepository;
import com.quickbite.repository.OrderRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 订单业务逻辑层
 * 职责：
 * - 处理订单创建的复杂业务逻辑
 * - 验证菜品是否存在，是否在售
 * - 计算订单总价
 * - 管理订单状态流转
 */
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private WebSocketNotificationService webSocketNotificationService;

    /**
     * 创建订单（核心业务逻辑）
     * @param items 订单项列表（前端传来的：菜品ID + 数量）
     * @param tableNumber 桌号（可选）
     * @return 创建成功的订单
     */
    public Order createOrder(List<OrderItemRequest> items, String tableNumber, String notes){
        // 第一步：验证订单项不能为空
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("订单项不能为空");
        }

        // 第二步：创建订单项列表并计算总价
        List<OrderItem> orderItems = new ArrayList<>();
        double totalPrice = 0;

        for(OrderItemRequest itemRequest : items){
            // 查询菜品是否存在
            MenuItem menuItem = menuItemRepository.findById(itemRequest.getMenuItemId()).orElseThrow(()-> new IllegalArgumentException("菜品不存在：" + itemRequest.getMenuItemId()));

            // 检查菜品是否在售
            if(!menuItem.isAvailable()){
                throw new IllegalArgumentException("菜品已下架：" + menuItem.getName());
            }

            // 检查数量是否合法
            if(itemRequest.getQuantity() <= 0){
                throw new IllegalArgumentException("菜品数量必须大于0: " + menuItem.getName());
            }

            // 创建订单项（快照数据）
            OrderItem orderItem = new OrderItem(menuItem.getId(), menuItem.getName(), menuItem.getPrice(), itemRequest.getQuantity());
            orderItems.add(orderItem);
            totalPrice += orderItem.getSubtotal(); // 累加小计
        }

        // 第三步：创建订单对象
        Order order = new Order();
        order.setItems(orderItems);
        order.setTotalPrice(totalPrice);
        order.setStatus(OrderStatus.PENDING); // 新订单状态为 PENDING
        order.setCreatedAt(Instant.now()); // 设置创建时间
        order.setTableNumber(tableNumber);
        order.setNotes(notes);

        // 第四步：保存数据到数据库
        Order savedOrder = orderRepository.save(order);

        // 第五步：发送 WebSocket 通知给所有厨房客户端
        OrderResponse orderResponse = OrderResponse.from(savedOrder);
        OrderNotification notification = OrderNotification.newOrder(orderResponse);
        webSocketNotificationService.notifyNewOrder(notification);

        return savedOrder;
    }

    /**
     * 根据 ID 查询订单
     */
    public Order getOrderById(String id){
        return orderRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("订单不存在：" + id));
    }

    /**
     * 根据多个状态查询订单（按创建时间倒序）
     * @param statuses 状态列表
     * @return 订单列表
     */
    public List<Order> getOrdersByStatuses(List<OrderStatus> statuses){
        return orderRepository.findByStatusInOrderByCreatedAtDesc(statuses);
    }

    /**
     * 根据状态查询订单（按创建时间倒序）
     * @param status 订单状态
     * @return 订单列表
     */
    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatusOrderByCreatedAtDesc(status);
    }

    /**
     * 根据时间范围查询订单
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 订单列表
     */
    public List<Order> getOrdersByDateRange(Instant startDate, Instant endDate) {
        return orderRepository.findByCreatedAtBetween(startDate, endDate);
    }

    /**
     * 根据状态和时间范围查询订单
     * @param status 订单状态
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 订单列表
     */
    public List<Order> getOrdersByStatusAndDateRange(OrderStatus status, Instant startDate, Instant endDate) {
        return orderRepository.findByStatusAndCreatedAtBetween(status, startDate, endDate);
    }

    /**
     * 查询所有订单（按创建时间倒序）
     * @return 订单列表
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }

    // ===== 分页查询方法（用于 Admin 后台系统） =====

    /**
     * 根据状态查询订单（分页）
     * @param status 订单状态
     * @param pageable 分页参数
     * @return 分页订单数据
     */
    public Page<Order> getOrdersByStatus(OrderStatus status, Pageable pageable) {
        return orderRepository.findByStatusOrderByCreatedAtDesc(status, pageable);
    }

    /**
     * 根据时间范围查询订单（分页）
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param pageable 分页参数
     * @return 分页订单数据
     */
    public Page<Order> getOrdersByDateRange(Instant startDate, Instant endDate, Pageable pageable) {
        return orderRepository.findByCreatedAtBetween(startDate, endDate, pageable);
    }

    /**
     * 根据状态和时间范围查询订单（分页）
     * @param status 订单状态
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @param pageable 分页参数
     * @return 分页订单数据
     */
    public Page<Order> getOrdersByStatusAndDateRange(OrderStatus status, Instant startDate, Instant endDate, Pageable pageable) {
        return orderRepository.findByStatusAndCreatedAtBetween(status, startDate, endDate, pageable);
    }

    /**
     * 查询所有订单（分页，按创建时间倒序）
     * @param pageable 分页参数
     * @return 分页订单数据
     */
    public Page<Order> getAllOrders(Pageable pageable) {
        return orderRepository.findAllByOrderByCreatedAtDesc(pageable);
    }

    /**
     * 获取订单统计数据
     * @return 统计数据
     */
    public OrderStatsResponse getOrderStats() {
        // 获取今天的时间范围（今天0点到现在）
        Instant todayStart = LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant();
        Instant now = Instant.now();

        // 查询今天的所有订单
        List<Order> todayOrders = orderRepository.findByCreatedAtBetween(todayStart, now);

        // 统计今日订单总数
        long todayOrderCount = todayOrders.size();

        // 统计今日总销售额（只统计 COMPLETED 状态的订单）
        double todayTotalRevenue = todayOrders.stream()
                .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                .mapToDouble(Order::getTotalPrice)
                .sum();

        // 统计各状态订单数量（所有订单，不只是今天）
        Map<String, Long> orderCountByStatus = new HashMap<>();
        for (OrderStatus status : OrderStatus.values()) {
            long count = orderRepository.findByStatus(status).size();
            orderCountByStatus.put(status.name(), count);
        }

        // 统计热门菜品（所有订单的订单项）
        Map<String, Integer> popularItems = new HashMap<>();
        List<Order> allOrders = orderRepository.findAll();
        for (Order order : allOrders) {
            for (OrderItem item : order.getItems()) {
                popularItems.put(
                        item.getName(),
                        popularItems.getOrDefault(item.getName(), 0) + item.getQuantity()
                );
            }
        }

        // 构建响应对象
        OrderStatsResponse response = new OrderStatsResponse();
        response.setTodayOrderCount(todayOrderCount);
        response.setTodayTotalRevenue(todayTotalRevenue);
        response.setOrderCountByStatus(orderCountByStatus);
        response.setPopularItems(popularItems);

        return response;
    }


    /**
     * 取消订单（只有 PENDING 状态可以取消）
     */
    public Order cancelOrder(String id){
        // 查询订单
        Order order = getOrderById(id);

        // 保存旧状态
        OrderStatus oldStatus = order.getStatus();

        // 检查状态是否允许取消
        if(oldStatus != OrderStatus.PENDING){
            throw new IllegalArgumentException("订单状态为：" + oldStatus + "，无法取消（只有 PENDING 状态可以取消）");
        }

        // 修改状态为 CANCELLED
        order.setStatus(OrderStatus.CANCELLED);
        order.setUpdatedAt(Instant.now());

        // 保存
        Order cancelledOrder = orderRepository.save(order);

        // 发送 WebSocket 通知给所有客户端
        OrderResponse orderResponse = OrderResponse.from(cancelledOrder);
        OrderStatusNotification notification = OrderStatusNotification.create(id, oldStatus, OrderStatus.CANCELLED, orderResponse);
        webSocketNotificationService.notifyOrderStatusUpdate(notification);

        return cancelledOrder;
    }

    /**
     * 更新订单状态（厨房系统用户）
     * @param id 订单 ID
     * @param newStatus 新状态
     */
    public Order updateOrderStatus(String id, OrderStatus newStatus){
        // 查询订单
        Order order = getOrderById(id);

        // 保存旧状态
        OrderStatus oldStatus = order.getStatus();

        // 验证状态流转是否合法
        validateStatusTransition(oldStatus, newStatus);

        // 更新状态
        order.setStatus(newStatus);
        order.setUpdatedAt(Instant.now());

        // 保存
        Order updatedOrder = orderRepository.save(order);

        // 发送 WebSocket 通知给所有客户端
        OrderResponse orderResponse = OrderResponse.from(updatedOrder);
        OrderStatusNotification notification = OrderStatusNotification.create(id, oldStatus, newStatus, orderResponse);
        webSocketNotificationService.notifyOrderStatusUpdate(notification);

        return updatedOrder;
    }

    /**
     * 验证订单状态流转是否合法
     */
    private void validateStatusTransition(OrderStatus currentStatus, OrderStatus newStatus){
        // 定义合法的状态流转规则
        boolean isValid = false;

        switch (currentStatus){
            case PENDING:
                // PENDING 可以转到 PREPARING 或 CANCELLED
                isValid = (newStatus == OrderStatus.PREPARING || newStatus == OrderStatus.CANCELLED);
                break;
            case PREPARING:
                // PREPARING 只能转到 COMPLETED
                isValid = (newStatus == OrderStatus.COMPLETED);
                break;
            case COMPLETED:
            case CANCELLED:
                // 终态，不能再转换
                isValid = false;
                break;
        }

        if(!isValid){
            throw new IllegalArgumentException("非法的状态流转：" + currentStatus + " -> " + newStatus);
        }
    }

    /**
     * 订单项请求 DTO （内部类）
     * 用于接收前端传来的数据
     */
    public static class OrderItemRequest{
        private String menuItemId; // 菜品 ID
        private int quantity;      // 数量

        // Getter & Setter
        public String getMenuItemId() {
            return menuItemId;
        }

        public void setMenuItemId(String menuItemId) {
            this.menuItemId = menuItemId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }
}
