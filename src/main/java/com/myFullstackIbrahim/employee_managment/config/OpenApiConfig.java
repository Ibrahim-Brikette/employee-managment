package com.myFullstackIbrahim.employee_managment.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger / OpenAPI setup (springdoc).
 *
 * UI   : http://localhost:8080/swagger-ui.html
 * Spec : http://localhost:8080/v3/api-docs
 *
 * Every endpoint requires the "bearerAuth" JWT by default; the public /auth endpoints
 * opt out with an empty @SecurityRequirements in AuthController.
 * In Swagger UI: call POST /auth/login, copy the "data" value (the access token),
 * click "Authorize" and paste it (without the "Bearer " prefix).
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Employee Management API",
                version = "v1",
                description = "REST API for employees, departments, leave requests and user accounts. "
                        + "Log in with POST /auth/login, then click Authorize and paste the access token."
        ),
        security = @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
)
@SecurityScheme(
        name = OpenApiConfig.BEARER_AUTH,
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Paste the access token returned by POST /auth/login (no 'Bearer ' prefix)."
)
public class OpenApiConfig {
    public static final String BEARER_AUTH = "bearerAuth";
}
