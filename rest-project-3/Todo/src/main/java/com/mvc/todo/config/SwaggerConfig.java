package com.mvc.todo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Swagger authentication"),security =@SecurityRequirement(name="bearerAuth"))
@SecurityScheme(name="bearerAuth",type = SecuritySchemeType.HTTP,scheme = "bearer",bearerFormat = "JWT")
public class SwaggerConfig {
    // Basic + Bcrypt
    // @SecurityScheme(name="basicAuth",type = SecuritySchemeType.HTTP,scheme = "basic")
    //@OpenAPIDefinition(info = @Info(title = "Swagger authentication"),security =@SecurityRequirement(name="basic"))
}
