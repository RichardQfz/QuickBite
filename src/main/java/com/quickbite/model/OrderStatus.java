package com.quickbite.model;

/**
 * 订单状态枚举
 * 状态流转规则：
 * PENDING → PREPARING → COMPLETED  (正常流程)
 * PENDING → CANCELLED              (顾客取消，只有 PENDING 状态可以取消)
 */
public enum OrderStatus {
    /**
     * 待处理 - 订单刚创建，等待厨房接单
     * 可以取消：是
     */
    PENDING,

    /**
     * 制作中 - 厨房已接单，正在制作
     * 可以取消：否（避免浪费食材）
     */
    PREPARING,

    /**
     * 已完成 - 制作完成，可以取餐
     * 可以取消：否（菜品已做好）
     */
    COMPLETED,

    /**
     * 已取消 - 顾客主动取消（仅限 PENDING 状态）
     * 这是终态，不能再转换到其他状态
     */
    CANCELLED
}
