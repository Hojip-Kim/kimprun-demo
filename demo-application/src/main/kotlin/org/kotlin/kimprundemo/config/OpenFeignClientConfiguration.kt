package org.kotlin.kimprundemo.config

import feign.Logger
import org.springframework.cloud.openfeign.EnableFeignClients
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
@EnableFeignClients(basePackages = ["org.kotlin.kimprundemo"])
class OpenFeignClientConfiguration {
    @Bean
    fun feignLoggerLevel(): Logger.Level = Logger.Level.FULL
}
