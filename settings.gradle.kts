rootProject.name = "kimprun-demo"

include("demo-api")
include("demo-application")
include("demo-batch")
include("demo-consumer")
include("db-migration")


pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}