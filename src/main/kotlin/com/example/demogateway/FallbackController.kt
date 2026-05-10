package com.example.demogateway

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Mono

@RestController
class FallbackController {

    @RequestMapping("/fallback/posts")
    fun postsFallback(): Mono<String> =
        Mono.just("Posts service is temporarily unavailable")

    @RequestMapping("/fallback/pokemon")
    fun pokemonFallback(): Mono<String> =
        Mono.just("Pokemon service is temporarily unavailable")

    @RequestMapping("/")
    fun root(): Mono<String> = Mono.just("DemoGateway is running")
}