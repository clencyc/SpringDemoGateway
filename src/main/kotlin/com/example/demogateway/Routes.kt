package com.example.demogateway

import org.springframework.cloud.gateway.route.RouteLocator
import org.springframework.cloud.gateway.route.builder.PredicateSpec
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class Routes(private val uriConfig: UriConfig) {

    @Bean
    fun myRoutes(builder: RouteLocatorBuilder): RouteLocator =
        builder.routes()
            .route("posts-service") { p: PredicateSpec ->
                p.path("/api/posts/**")
                    .filters { f ->
                        f.rewritePath("/api/posts/(?<segment>.*)", "/\${segment}")
                            .addRequestHeader("X-Gateway-Source", "demo-gateway")
                    }
                    .uri(uriConfig.posts)
            }
            .route("pokemon-service") { p: PredicateSpec ->
                p.path("/api/pokemon/**")
                    .filters { f ->
                        f.rewritePath("/api/pokemon/(?<segment>.*)", "/api/v2/\${segment}")
                            .addRequestHeader("X-Gateway-Source", "demo-gateway")
                    }
                    .uri(uriConfig.pokemon)
            }
            .build()
}