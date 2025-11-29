package com.quickbite.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security 配置
 *
 * 当前配置：开发环境 - 允许所有请求（无需认证）
 *
 * 未来计划：
 * - 添加基于角色的访问控制（CUSTOMER, KITCHEN, ADMIN）
 * - 实现简化的认证系统
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 禁用 CSRF 保护（适用于纯 API 项目）
            .csrf(csrf -> csrf.disable())

            // 禁用 HTTP Basic 认证
            .httpBasic(basic -> basic.disable())

            // 禁用表单登录
            .formLogin(form -> form.disable())

            // 禁用默认的注销功能
            .logout(logout -> logout.disable())

            // 允许所有请求（无需认证）
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            );

        return http.build();
    }
}
