package com.quickbite.repository;

import com.quickbite.model.MenuItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends MongoRepository<MenuItem, String> {
    // Spring Data 自动提供以下方法（不用写实现）：
    // - save(MenuItem item)           保存/更新菜品
    // - findById(String id)            根据 ID 查询
    // - findAll()                      查询所有菜品
    // - deleteById(String id)          根据 ID 删除
    // - count()                        统计数量

    // 可以通过方法名自动生成查询（Spring 的魔法！）
    List<MenuItem> findByAvailable(boolean available);  // 查询所有在售/下架的菜品

    List<MenuItem> findByCategory(String category);     // 根据分类查询

    List<MenuItem> findByNameContaining(String keyword); // 模糊搜索菜名
}
