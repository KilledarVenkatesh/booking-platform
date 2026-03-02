
package com.pw.booking.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Booking Platform API",
                version = "v1",
                description = "APIs for movie ticket booking platform"
        )
)
public class OpenApiConfig {}
