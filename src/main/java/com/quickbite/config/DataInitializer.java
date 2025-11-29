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
            MenuItem item1 = new MenuItem();
            item1.setName("宫保鸡丁");
            item1.setDescription("经典川菜，鸡肉鲜嫩，花生酥脆");
            item1.setNameEn("Kung Pao Chicken");
            item1.setDescriptionEn("Classic Sichuan dish with tender chicken and crispy peanuts");
            item1.setCategory("主食");
            item1.setCategoryEn("Main Course");
            item1.setPrice(38.0);
            item1.setAvailable(true);
            menuItemRepository.save(item1);

            MenuItem item2 = new MenuItem();
            item2.setName("麻婆豆腐");
            item2.setDescription("四川名菜，麻辣鲜香");
            item2.setNameEn("Mapo Tofu");
            item2.setDescriptionEn("Famous Sichuan dish, spicy and flavorful");
            item2.setCategory("主食");
            item2.setCategoryEn("Main Course");
            item2.setPrice(28.0);
            item2.setAvailable(true);
            menuItemRepository.save(item2);

            MenuItem item3 = new MenuItem();
            item3.setName("可乐");
            item3.setDescription("冰镇可口可乐");
            item3.setNameEn("Coca Cola");
            item3.setDescriptionEn("Ice-cold Coca Cola");
            item3.setCategory("饮料");
            item3.setCategoryEn("Beverage");
            item3.setPrice(5.0);
            item3.setAvailable(true);
            menuItemRepository.save(item3);

            MenuItem item4 = new MenuItem();
            item4.setName("红烧肉");
            item4.setDescription("肥而不腻，软糯香甜（暂时售罄）");
            item4.setNameEn("Braised Pork");
            item4.setDescriptionEn("Rich and tender braised pork belly (Sold Out)");
            item4.setCategory("主食");
            item4.setCategoryEn("Main Course");
            item4.setPrice(48.0);
            item4.setAvailable(false);  // 注意：这个设为 false，测试下架功能
            menuItemRepository.save(item4);

            MenuItem item5 = new MenuItem();
            item5.setName("炒饭");
            item5.setDescription("蛋炒饭，简单美味");
            item5.setNameEn("Fried Rice");
            item5.setDescriptionEn("Simple and delicious egg fried rice");
            item5.setCategory("主食");
            item5.setCategoryEn("Main Course");
            item5.setPrice(18.0);
            item5.setAvailable(true);
            menuItemRepository.save(item5);

            System.out.println("测试数据初始化完成！共插入 " + menuItemRepository.count() + " 条菜品数据");
        } else {
            System.out.println("数据库已有数据，跳过初始化。当前菜品数量：" + menuItemRepository.count());
        }
    }
}

