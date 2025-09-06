package com.sae.gatewayserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayserverApplication {

	public static void main(String[] args) {
		SpringApplication.run(GatewayserverApplication.class, args);
	}
    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return
            builder.routes()
                    .route(predicateSpec -> predicateSpec
                            .path("/SaeBank/accounts/**")
                            .filters(
                                    gatewayFilterSpec -> gatewayFilterSpec.rewritePath(
                                            "/SaeBank/accounts/(?<segment>.*)","/${segment}"
                                    ))
                                    .uri("lb://ACCOUNTS"))
                    .route(predicateSpec -> predicateSpec
                            .path("/SaeBank/cards/**")
                            .filters(
                                    gatewayFilterSpec -> gatewayFilterSpec.rewritePath(
                                            "/SaeBank/cards/(?<segment>.*)","/${segment}"
                                    ))
                            .uri("lb://CARDS"))
                    .route(predicateSpec -> predicateSpec
                            .path("/SaeBank/loans/**")
                            .filters(
                                    gatewayFilterSpec -> gatewayFilterSpec.rewritePath(
                                            "/SaeBank/loans/(?<segment>.*)","/${segment}"
                                    ))
                            .uri("lb://LOANS")).build();

    }
}
