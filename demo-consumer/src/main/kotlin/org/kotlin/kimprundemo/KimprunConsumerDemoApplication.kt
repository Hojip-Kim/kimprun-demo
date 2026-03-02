package org.kotlin.kimprundemo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KimprunConsumerDemoApplication

fun main(args: Array<String>) {
    runApplication<KimprunConsumerDemoApplication>(*args)
}
