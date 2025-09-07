package org.mhd.apigateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("greeting", r -> r.path("/api/greet/**")
                        .filters(f -> f.circuitBreaker(c -> c
                                .setName("greeting")
                                .setFallbackUri("forward:/fallback/greet")
                        ))
                        .uri("lb://greeting-service"))
                .build();
    }
}
