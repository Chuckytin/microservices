package com.microservices.order.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

//@FeignClient(value = "inventory", url = "${inventory.service.url}")
public interface InventoryClient {

    Logger log = LoggerFactory.getLogger(InventoryClient.class);

    /**
     * Elige @GetExchange cuando:
     * Tu proyecto es simple, sin microservicios complejos
     * No usas Eureka/Consul
     * Quieres mantener el stack lo más limpio posible
     * Prefieres código explícito sobre magia
     * ---
     * Elige Feign (lo comentado //) cuando:
     * Tienes un ecosistema de microservicios con service discovery
     * Usas Spring Cloud Netflix/Eureka
     * Necesitas load balancing automático
     * Quieres integración con circuit breakers (Resilience4j)
     * Ya tienes experiencia con Feign en otros proyectos
     */
    //@RequestMapping(method = RequestMethod.GET, value = "/api/v1/inventory")
    @GetExchange("/api/v1/inventory")
    @CircuitBreaker(name = "inventory", fallbackMethod = "inventoryFallback")
    @Retry(name = "inventory")
    boolean isInStock(@RequestParam String skuCode, @RequestParam Integer quantity);

    default boolean inventoryFallback(String skuCode, Integer quantity, Throwable throwable) {
        log.info("Cannot get inventory for skycode {}, failure reason: {}", skuCode, throwable.getMessage());
        return false;
    }

}
