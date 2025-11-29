package com.quickbite.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * WebSocket 配置类
 * 作用：
 * - 启用 WebSocket 消息代理
 * - 配置 STOMP 端点（客户端连接的入口）
 * - 配置消息路由规则
 *
 * 使用场景：
 * - 厨房 iPad 实时接收新订单通知
 * - 所有客户端实时接收订单状态更新
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * 配置消息代理
     * @param registry 消息代理注册表
     */
    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // 启用简单消息代理，用于向客户端广播消息
        // 客户端订阅 /topic/... 的消息会自动接收服务器推送的内容
        registry.enableSimpleBroker("/topic");

        // 设置应用程序目的地前缀
        // 客户端发送到服务器的消息，目的地以 /app 开头
        registry.setApplicationDestinationPrefixes("/app");
    }

    /**
     * 注册 STOMP 端点
     * @param registry STOMP 端点注册表
     */
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // 注册 WebSocket 端点：/ws
        // 前端通过 ws://localhost:8080/ws 连接到 WebSocket 服务器
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") // 允许所有来源（开发环境）
                .withSockJS(); // 启用 SockJS 降级选项（兼容不支持 WebSocket 的浏览器）
    }
}
