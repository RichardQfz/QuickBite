package com.quickbite.service;

import com.quickbite.dto.OrderNotification;
import com.quickbite.dto.OrderStatusNotification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

/**
 * WebSocket 通知服务
 * 职责：
 * - 向所有连接的客户端广播实时消息
 * - 支持新订单通知（厨房系统）
 * - 支持订单状态更新通知（所有客户端）
 */
@Service
public class WebSocketNotificationService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    /**
     * 广播新订单通知（发送给所有厨房客户端）
     * 主题：/topic/kitchen/orders
     * @param notification 订单通知
     */
    public void notifyNewOrder(OrderNotification notification) {
        messagingTemplate.convertAndSend("/topic/kitchen/orders", notification);
        System.out.println("✅ 广播新订单通知：订单 ID = " + notification.getOrder().getId());
    }

    /**
     * 广播订单状态更新通知（发送给所有客户端）
     * 主题：/topic/orders/status
     * @param notification 订单状态通知
     */
    public void notifyOrderStatusUpdate(OrderStatusNotification notification) {
        messagingTemplate.convertAndSend("/topic/orders/status", notification);
        System.out.println("✅ 广播订单状态更新：订单 ID = " + notification.getOrderId() + "，" +
                notification.getOldStatus() + " -> " + notification.getNewStatus());
    }
}
