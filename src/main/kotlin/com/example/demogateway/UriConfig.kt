package com.example.demogateway

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationProperties

@SpringBootApplication
@ConfigurationProperties(prefix="app.services")
class UriConfig {
    var posts: String = "https://jsonplaceholder.typicode.com"
    var pokemon: String = "https://pokeapi.co"
}