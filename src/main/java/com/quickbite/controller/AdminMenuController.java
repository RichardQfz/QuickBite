package com.quickbite.controller;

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

    // 1.添加新菜品
    @PostMapping
    public ResponseEntity<MenuItem> createMenuItem(@RequestBody CreateMenuItemRequest request) {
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

        // 返回201 Created状态码+创建的对象
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    // 2.修改菜品信息
    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable String id, @RequestBody UpdateMenuItemRequest request) {
        // 先查询菜品是否存在
        Optional<MenuItem> optionalItem = menuItemRepository.findById(id);

        if (optionalItem.isEmpty()) {
            // 如果不存在，返回404 Not Found
            return ResponseEntity.notFound().build();
        }

        // 获取现有的菜品
        MenuItem menuItem = optionalItem.get();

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

        // 返回 200 OK + 更新后的对象
        return ResponseEntity.ok(updatedItem);
    }

    // 3.删除菜品
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable String id) {
        // 检查菜品是否存在
        if(!menuItemRepository.existsById(id)){
            return ResponseEntity.notFound().build();
        }

        // 删除菜品
        menuItemRepository.deleteById(id);

        // 删除成功，没有返回内容（204 No Content）
        return ResponseEntity.noContent().build();
    }

    // 4.上下架菜品
    @PatchMapping("/{id}/available")
    public ResponseEntity<MenuItem> toggleAvailable(@PathVariable String id, @RequestParam boolean available) {
        // 查询菜品
        Optional<MenuItem> optionalItem = menuItemRepository.findById(id);

        if(optionalItem.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        // 修改上架状态
        MenuItem menuItem = optionalItem.get();
        menuItem.setAvailable(available);

        // 保存
        MenuItem updatedItem = menuItemRepository.save(menuItem);

        // 返回更新后的对象
        return ResponseEntity.ok(updatedItem);
    }
}
