package com.master.service.gateway.config;

//@Configuration
//public class GatewayConfig {
// 
//    @Bean
//    public RouteLocator customRouteLocator(RouteLocatorBuilder builder, ValidateSessionFilter validateSessionFilter) {
//        return builder.routes()
//            .route("helloRoute", r -> r.path("/api/hello")
//                .filters(f -> f.stripPrefix(1)
//                              .filter(validateSessionFilter))
//                .uri("http://localhost:8080"))
//            .build();
//    }
//}
