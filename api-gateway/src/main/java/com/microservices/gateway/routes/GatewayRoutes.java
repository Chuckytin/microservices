package com.microservices.gateway.routes;

import org.springframework.cloud.gateway.server.mvc.filter.CircuitBreakerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import java.net.URI;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.rewritePath;
import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

@Configuration
public class GatewayRoutes {

    @Bean
    @SuppressWarnings("unchecked")
    RouterFunction<ServerResponse> routes() {
        RouterFunction<ServerResponse> order = orderRoute();
        RouterFunction<ServerResponse> inventory = inventoryRoute();
        RouterFunction<ServerResponse> product = productRoute();
        RouterFunction<ServerResponse> swagger = swaggerRoutes();
        return (RouterFunction<ServerResponse>) order.andOther(inventory).andOther(product).andOther(swagger);
    }

    private RouterFunction<ServerResponse> orderRoute() {
        return GatewayRouterFunctions.route("order")
                .route(path("/api/v1/order/**"), http())
                .before(uri("http://localhost:8081"))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("orderCircuitBreaker",
                        URI.create("forward:/fallback/order")))
                .build();
    }

    private RouterFunction<ServerResponse> inventoryRoute() {
        return GatewayRouterFunctions.route("inventory")
                .route(path("/api/v1/inventory/**"), http())
                .before(uri("http://localhost:8082"))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("inventoryCircuitBreaker",
                        URI.create("forward:/fallback/inventory")))
                .build();
    }

    private RouterFunction<ServerResponse> productRoute() {
        return GatewayRouterFunctions.route("product")
                .route(path("/api/v1/product/**"), http())
                .before(uri("http://localhost:8083"))
                .filter(CircuitBreakerFilterFunctions.circuitBreaker("productCircuitBreaker",
                        URI.create("forward:/fallback/product")))
                .build();
    }

    @SuppressWarnings("unchecked")
    private RouterFunction<ServerResponse> swaggerRoutes() {
        RouterFunction<ServerResponse> product = GatewayRouterFunctions.route("swagger-product")
                .route(path("/aggregate/product-service/**"), http())
                .before(rewritePath("/aggregate/product-service/(?<remaining>.*)", "/${remaining}"))
                .before(uri("http://localhost:8083"))
                .build();

        RouterFunction<ServerResponse> order = GatewayRouterFunctions.route("swagger-order")
                .route(path("/aggregate/order-service/**"), http())
                .before(rewritePath("/aggregate/order-service/(?<remaining>.*)", "/${remaining}"))
                .before(uri("http://localhost:8081"))
                .build();

        RouterFunction<ServerResponse> inventory = GatewayRouterFunctions.route("swagger-inventory")
                .route(path("/aggregate/inventory-service/**"), http())
                .before(rewritePath("/aggregate/inventory-service/(?<remaining>.*)", "/${remaining}"))
                .before(uri("http://localhost:8082"))
                .build();

        return (RouterFunction<ServerResponse>) product.andOther(order).andOther(inventory);
    }

}