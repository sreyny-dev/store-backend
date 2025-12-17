package com.acleda.apigatewayservice.security;//package com.acleda.apigatewayservice.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Slf4j
@Component
public class GatewayLoggingFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String incomingPath = exchange.getRequest().getPath().toString();
        log.info("Incoming request path: {}", incomingPath);

        return chain.filter(exchange).doOnSuccess(aVoid -> {
            // This runs after the response is returned
            String finalPath = exchange.getRequest().getPath().toString();
            log.info("Forwarded request path: {}", finalPath);
            log.info("Response status code: {}", exchange.getResponse().getStatusCode());
        });
    }

    @Override
    public int getOrder() {
        return -1; // Make sure it runs early
    }
}

