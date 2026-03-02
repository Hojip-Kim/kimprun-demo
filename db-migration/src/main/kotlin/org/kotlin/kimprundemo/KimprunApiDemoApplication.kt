package org.kotlin.kimprundemo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(
    scanBasePackageClasses = [
        KimprunApiDemoApplication::class,
        KimprunDemoApplication::class
    ]
)
class KimprunApiDemoApplication

fun main(args: Array<String>) {
    runApplication<KimprunApiDemoApplication>(*args)
}
