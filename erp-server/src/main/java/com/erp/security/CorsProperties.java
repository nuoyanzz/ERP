package com.erp.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 跨域配置。
 * <p>
 * 留空表示本地开发：允许任意来源，但不携带凭据（此时不放开接口文档）。
 * 配置了白名单即视为生产部署：只允许列出的来源并允许携带凭据。
 */
@Data
@Component
@ConfigurationProperties(prefix = "erp.cors")
public class CorsProperties {

    private List<String> allowedOrigins = new ArrayList<>();
}