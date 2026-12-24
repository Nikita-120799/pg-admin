
package com.pg.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@Configuration
public class GatewayRoutesConfig {

	@Bean
	public RouterFunction<ServerResponse> merchantRoute() {

		return route("merchant-service")
				.route(request -> request.path().startsWith("/api/merchants"), http())
				.filter(lb("MERCHANT-SERVICE"))
				.build();

	}
}
