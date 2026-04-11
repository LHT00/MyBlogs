package com.example.myblogs.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * OpenAPI 文档配置类
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI myBlogsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MyBlogs API")
                        .description("个人博客系统接口文档")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("MyBlogs Team")
                                .email("support@myblogs.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("本地开发服务器")
                ));
    }
}
