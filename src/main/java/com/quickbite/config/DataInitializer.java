package com.quickbite.config;

import com.quickbite.model.MenuItem;
import com.quickbite.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Override
    public void run(String... args) throws Exception {
        // 检查数据库是否为空
        if (menuItemRepository.count() == 0) {
            System.out.println("数据库为空，正在初始化测试数据...");

            // 插入测试菜品
            menuItemRepository.save(new MenuItem(
                    null,  // id 为 null，MongoDB 会自动生成
                    "宫保鸡丁",
                    "经典川菜，鸡肉鲜嫩，花生酥脆",
                    38.0,
                    true,
                    "主食",
                    null
            ));

            menuItemRepository.save(new MenuItem(
                    null,
                    "麻婆豆腐",
                    "四川名菜，麻辣鲜香",
                    28.0,
                    true,
                    "主食",
                    null
            ));

            menuItemRepository.save(new MenuItem(
                    null,
                    "可乐",
                    "冰镇可口可乐",
                    5.0,
                    true,
                    "饮料",
                    null
            ));

            menuItemRepository.save(new MenuItem(
                    null,
                    "红烧肉",
                    "肥而不腻，软糯香甜（暂时售罄）",
                    48.0,
                    false,  // 注意：这个设为 false，测试下架功能
                    "主食",
                    null
            ));

            menuItemRepository.save(new MenuItem(
                    null,
                    "炒饭",
                    "蛋炒饭，简单美味",
                    18.0,
                    true,
                    "主食",
                    null
            ));

            System.out.println("测试数据初始化完成！共插入 " + menuItemRepository.count() + " 条菜品数据");
        } else {
            System.out.println("数据库已有数据，跳过初始化。当前菜品数量：" + menuItemRepository.count());
        }
    }
}

