package com.quickbite.dto;

import lombok.Data;

import java.util.Map;

/**
 * 订单统计数据响应 DTO
 * 用于 GET /admin/stats 接口返回
 */
@Data
public class OrderStatsResponse {
    /**
     * 今日订单总数
     */
    private long todayOrderCount;

    /**
     * 今日总销售额
     */
    private double todayTotalRevenue;

    /**
     * 各状态订单数量
     * 例如：{"PENDING": 5, "PREPARING": 3, "COMPLETED": 20, "CANCELLED": 2}
     */
    private Map<String, Long> orderCountByStatus;

    /**
     * 热门菜品排行（菜品名称 -> 销售数量）
     * 例如：{"宫保鸡丁": 50, "麻婆豆腐": 35, "鱼香肉丝": 28}
     */
    private Map<String, Integer> popularItems;
}
