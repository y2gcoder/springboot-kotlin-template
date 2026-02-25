package io.y2gcoder.springboot

import org.springframework.boot.fromApplication
import org.springframework.boot.with

fun main(args: Array<String>) {
    fromApplication<SpringBootKotlinTemplateApplication>()
        .with(TestcontainersConfiguration::class)
        .run(*args)
}
