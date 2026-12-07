package com.egao.common.core.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.FormContentFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * WebMvc配置, 拦截器、资源映射等都在此配置
 * @author system
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 操作指南本地目录（例如 Windows：E:/xxx/操作指南），不配则不映射
     */
    @Value("${operation-guide.dir:}")
    private String operationGuideDir;

    /**
     * 支持跨域访问
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry
                // 被允许跨域的接口地址 /**所有
                .addMapping("/**")
                // 相应时间 单位秒
                .maxAge(3600)
                // 允许的请求方式
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // 允许请求头
                .allowedHeaders("Content-Type", "x-requested-with", "X-Custom-Header", "Authorization", "X_Requested_With")
                // 允许的请求域访问我们的跨域资源
                .allowedOrigins("*");
    }

    /**
     * 将本地「操作指南」目录映射为 HTTP 静态资源（挂在 /api/publicly 下，走 Security 白名单）
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        if (!StringUtils.hasText(operationGuideDir)) {
            return;
        }
        try {
            Path path = Paths.get(operationGuideDir.trim());
            String location = path.toAbsolutePath().normalize().toUri().toString();
            if (!location.endsWith("/")) {
                location += "/";
            }
            registry.addResourceHandler("/api/publicly/operation-guide/**")
                    .addResourceLocations(location);
        } catch (Exception ignored) {
            // 路径无效时跳过映射，避免启动失败
        }
    }

    /**
     * 支持PUT、DELETE请求
     */
    @Bean
    public FormContentFilter httpPutFormContentFilter() {
        return new FormContentFilter();
    }

}