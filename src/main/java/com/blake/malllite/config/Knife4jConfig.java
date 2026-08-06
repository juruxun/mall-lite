package com.blake.malllite.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//接口文档阶段：自动生成在线API文档
@Configuration
public class Knife4jConfig {

    @Bean
    public OpenAPI customAPI(){

        return  new OpenAPI()
                //接口文档基本信息
                .info(new Info()
                        .title("MallLite接口文档")
                        .description("商城项目API接口")
                        .version("1.0"))

                //全局开启JWT认证 Swagger全局Token。Bearer 你的JWT所有接口自动带Token。
                .addSecurityItem(new SecurityRequirement().addList("Authorization"))
                .components(new Components().addSecuritySchemes("Authorization", new SecurityScheme()
                                                .name("Authorization")
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                );
    }

}
