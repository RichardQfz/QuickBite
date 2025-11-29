package com.quickbite.dto;

import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * 分页响应格式
 * 用于包装分页数据，主要用于老板后台查询历史订单
 */
@Data
public class PageResponse<T> {
    /**
     * 当前页的数据列表
     */
    private List<T> content;

    /**
     * 总元素数量
     */
    private long totalElements;

    /**
     * 总页数
     */
    private int totalPages;

    /**
     * 当前页码（从0开始）
     */
    private int currentPage;

    /**
     * 每页数量
     */
    private int size;

    /**
     * 是否有下一页
     */
    private boolean hasNext;

    /**
     * 是否有上一页
     */
    private boolean hasPrevious;

    /**
     * 私有构造函数
     */
    private PageResponse() {
    }

    /**
     * 从 Spring Data 的 Page 对象创建
     * @param page Spring Data Page 对象
     */
    public static <T> PageResponse<T> from(Page<T> page) {
        PageResponse<T> response = new PageResponse<>();
        response.setContent(page.getContent());
        response.setTotalElements(page.getTotalElements());
        response.setTotalPages(page.getTotalPages());
        response.setCurrentPage(page.getNumber());
        response.setSize(page.getSize());
        response.setHasNext(page.hasNext());
        response.setHasPrevious(page.hasPrevious());
        return response;
    }
}
