package com.demo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseUpgradeConfig implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseUpgradeConfig.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void run(String... args) {
        try {
            upgradeUserTable();
        } catch (Exception e) {
            logger.error("数据库升级失败", e);
        }
    }

    private void upgradeUserTable() {
        logger.info("开始检查user表结构...");
        
        addColumnIfNotExists("user", "nickname", "VARCHAR(50) COMMENT '昵称'");
        addColumnIfNotExists("user", "email", "VARCHAR(100) COMMENT '邮箱'");
        addColumnIfNotExists("user", "phone", "VARCHAR(20) COMMENT '手机号'");
        
        logger.info("user表结构检查完成");
    }

    private void addColumnIfNotExists(String tableName, String columnName, String columnDefinition) {
        try {
            String checkSql = "SELECT COUNT(*) FROM information_schema.columns " +
                             "WHERE table_schema = DATABASE() " +
                             "AND table_name = ? " +
                             "AND column_name = ?";
            
            Integer count = jdbcTemplate.queryForObject(checkSql, Integer.class, tableName, columnName);
            
            if (count != null && count == 0) {
                String alterSql = String.format("ALTER TABLE %s ADD COLUMN %s %s", 
                                               tableName, columnName, columnDefinition);
                jdbcTemplate.execute(alterSql);
                logger.info("成功添加字段: {}.{}", tableName, columnName);
            } else {
                logger.info("字段已存在: {}.{}", tableName, columnName);
            }
        } catch (Exception e) {
            logger.error("添加字段失败: {}.{}, 错误: {}", tableName, columnName, e.getMessage());
        }
    }
}
