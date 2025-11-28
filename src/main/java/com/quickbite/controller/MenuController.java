package com.quickbite.controller;

import com.quickbite.model.MenuItem;
import com.quickbite.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {
    @Autowired
    private MenuItemRepository menuItemRepository;

    // 获取所有在售菜品
    @GetMapping
    public List<MenuItem> getAllAvailableMenuItems() {
        return menuItemRepository.findByAvailable(true);
    }

    // 获取所有菜品（包括下架的，方便测试）
    @GetMapping("/all")
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }
}
