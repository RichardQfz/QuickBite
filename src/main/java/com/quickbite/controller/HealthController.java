package com.quickbite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @Autowired
    private MongoTemplate mongoTemplate;

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/health/db")
    public String testDatabase() {
        try {
            // 尝试获取数据库名称
            String dbName = mongoTemplate.getDb().getName();

            // 尝试列出所有集合（表）
            long collectionCount = mongoTemplate.getCollectionNames().size();

            return "Database connected! \n" +
                    "Database name: " + dbName + "\n" +
                    "Collection count: " + collectionCount;
        }
        catch (Exception e) {
            return "Database connect failed: " + e.getMessage();
        }
    }
}
