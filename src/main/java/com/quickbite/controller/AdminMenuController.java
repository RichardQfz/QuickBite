package com.quickbite.controller;

import com.quickbite.dto.ApiResponse;
import com.quickbite.dto.CreateMenuItemRequest;
import com.quickbite.dto.UpdateMenuItemRequest;
import com.quickbite.model.MenuItem;
import com.quickbite.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/admin/menu")
public class AdminMenuController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    // 0. 获取所有菜品（包括下架的）
    @GetMapping
    public ResponseEntity<ApiResponse<java.util.List<MenuItem>>> getAllMenuItems() {
        java.util.List<MenuItem> menuItems = menuItemRepository.findAll();
        return ResponseEntity.ok(ApiResponse.success(menuItems, "获取菜品列表成功"));
    }

    // 1.添加新菜品
    @PostMapping
    public ResponseEntity<ApiResponse<MenuItem>> createMenuItem(@RequestBody CreateMenuItemRequest request) {
        // 创建新的MenuItem对象
        MenuItem menuItem = new MenuItem();
        menuItem.setName(request.getName());
        menuItem.setDescription(request.getDescription());
        menuItem.setPrice(request.getPrice());
        menuItem.setCategory(request.getCategory());
        menuItem.setImageUrl(request.getImageUrl());
        menuItem.setAvailable(true); // 新菜品默认上架

        // 保存到数据库
        MenuItem savedItem = menuItemRepository.save(menuItem);

        // 返回201 Created状态码+统一响应格式
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(savedItem, "菜品创建成功"));
    }

    // 2.修改菜品信息
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MenuItem>> updateMenuItem(@PathVariable String id, @RequestBody UpdateMenuItemRequest request) {
        // 先查询菜品是否存在
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("菜品不存在：" + id));

        // 只更新前端传来的字段
        if(request.getName() != null){
            menuItem.setName(request.getName());
        }
        if(request.getDescription() != null){
            menuItem.setDescription(request.getDescription());
        }
        if(request.getPrice() != null){
            menuItem.setPrice(request.getPrice());
        }
        if(request.getCategory() != null){
            menuItem.setCategory(request.getCategory());
        }
        if(request.getImageUrl() != null){
            menuItem.setImageUrl(request.getImageUrl());
        }

        // 保存更新后的菜品
        MenuItem updatedItem = menuItemRepository.save(menuItem);

        // 返回统一响应格式
        return ResponseEntity.ok(ApiResponse.success(updatedItem, "菜品更新成功"));
    }

    // 3.删除菜品
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteMenuItem(@PathVariable String id) {
        // 检查菜品是否存在
        if(!menuItemRepository.existsById(id)){
            throw new IllegalArgumentException("菜品不存在：" + id);
        }

        // 删除菜品
        menuItemRepository.deleteById(id);

        // 返回统一响应格式
        return ResponseEntity.ok(ApiResponse.success(null, "菜品删除成功"));
    }

    // 4.上下架菜品
    @PatchMapping("/{id}/available")
    public ResponseEntity<ApiResponse<MenuItem>> toggleAvailable(@PathVariable String id, @RequestParam boolean available) {
        // 查询菜品
        MenuItem menuItem = menuItemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("菜品不存在：" + id));

        // 修改上架状态
        menuItem.setAvailable(available);

        // 保存
        MenuItem updatedItem = menuItemRepository.save(menuItem);

        // 返回统一响应格式
        String message = available ? "菜品已上架" : "菜品已下架";
        return ResponseEntity.ok(ApiResponse.success(updatedItem, message));
    }
}
