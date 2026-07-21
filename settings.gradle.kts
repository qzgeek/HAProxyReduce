pluginManagement {
    val kotlinVersion: String = "2.2.0"

    plugins {
        kotlin("jvm") version kotlinVersion
    }
}
rootProject.name = "HAProxyReduce"

include(":common")
include(":velocity")
include(":paper")
