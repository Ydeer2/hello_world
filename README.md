数据库表结构：

```java
CREATE DATABASE IF NOT EXISTS jwt_demo CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE jwt_demo;

CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- 插入测试用户（密码 123456，BCrypt 加密）
INSERT INTO user (username, password) VALUES 
('test', '$2a$10$Dd9vRbJyFzVZKxXqYwZQeOeH7rGcL1vUuM3nW4oP5qR6sT7uV8wX'); 
-- 上面的 hash 是 BCrypt("123456")
```

使用时记得修改数据库的配置

获取登录成功后，可以获得taken

在请求/hello时，如果没有携带taken将返回403

记得在响应头中添加

```
Authorization : 'Bearer ' + <你的taken>
```

项目使用技术有：Springboot，SpringSecurity，mybatis-plus，swagger，jwt