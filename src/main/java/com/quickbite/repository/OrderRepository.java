package com.quickbite.repository;

import com.quickbite.model.Order;
import com.quickbite.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface OrderRepository extends MongoRepository<Order, String>{
    // Spring Data 自动提供的方法（不用写实现）：
    // - save(Order order)           保存/更新订单
    // - findById(String id)         根据 ID 查询
    // - findAll()                   查询所有订单
    // - deleteById(String id)       根据 ID 删除
    // - count()                     统计订单数量

    // 自定义查询方法（Spring 根据方法名自动生成实现）

    /**
     * 根据状态查询订单
     * 用途：厨房系统查询 PENDING 和 PREPARING 的订单
     */
    List<Order> findByStatus(OrderStatus status);

    /**
     * 根据状态查询订单，并按创建时间倒序排序（最新的在前）
     * 用途：厨房看板显示最新的订单
     */
    List<Order> findByStatusOrderByCreatedAtDesc(OrderStatus status);

    /**
     * 查询多个状态的订单
     * 用途：厨房系统同时查询 PENDING 和 PREPARING 的订单
     */
    List<Order> findByStatusIn(List<OrderStatus> statuses);

    /**
     * 查询多个状态的订单，并按创建时间倒序排列（最新的在前）
     * 用途：厨房系统同时查询 PENDING 和 PREPARING 的订单，并按时间顺序排列
     */
    List<Order> findByStatusInOrderByCreatedAtDesc(List<OrderStatus> statuses);

    /**
     * 查询某个时间段的订单
     * 用途：老板统计今天的订单（createdAt >= 今天0点 AND createdAt < 明天0点）
     */
    List<Order> findByCreatedAtBetween(Instant start, Instant end);

    /**
     * 查询某个时间段内某个状态的订单
     * 用途：老板统计今天已完成的订单
     */
    List<Order> findByStatusAndCreatedAtBetween(OrderStatus status, Instant start, Instant end);

    /**
     * 按创建时间倒序查询所有订单（最新的在前）
     * 用途：后台管理查看所有订单
     */
    List<Order> findAllByOrderByCreatedAtDesc();

    // ===== 分页查询方法（用于 Admin 后台系统） =====

    /**
     * 根据状态查询订单，并按创建时间倒序排序（分页）
     * 用途：老板后台分页查看特定状态的订单
     */
    Page<Order> findByStatusOrderByCreatedAtDesc(OrderStatus status, Pageable pageable);

    /**
     * 查询某个时间段的订单（分页）
     * 用途：老板后台分页查看特定时间段的订单
     */
    Page<Order> findByCreatedAtBetween(Instant start, Instant end, Pageable pageable);

    /**
     * 查询某个时间段内某个状态的订单（分页）
     * 用途：老板后台分页查看特定时间段和状态的订单
     */
    Page<Order> findByStatusAndCreatedAtBetween(OrderStatus status, Instant start, Instant end, Pageable pageable);

    /**
     * 按创建时间倒序查询所有订单（分页）
     * 用途：老板后台分页查看所有订单
     */
    Page<Order> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
