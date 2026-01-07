package com.hewo.hw.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @BelongsProject: ai-project
 * @BelongsPackage: com.tianji.aiproject.config
 * @Author: hanhaitao
 * @CreateTime: 2025-11-16  13:52
 * @Description:
 * @Version: 1.0
 */
@Configuration
public class SpringMVCConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}
