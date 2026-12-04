package com.web.server

import io.ktor.server.engine.*
import io.ktor.server.netty.*
import java.io.File

object Application {

    const val PORT_PROPERTY = "machina.web.port"
    const val PORT_ENV = "MACHINA_WEB_PORT"
    const val CONTENT_PROPERTY = "machina.web.content"
    const val CONTENT_ENV = "MACHINA_WEB_CONTENT"
    const val DEFAULT_PORT = 8085

    @JvmStatic
    fun main(args: Array<String>) {
        val port = resolvePort(System.getProperty(PORT_PROPERTY), System.getenv(PORT_ENV))
        val contentRoot = resolveContentRoot(System.getProperty(CONTENT_PROPERTY), System.getenv(CONTENT_ENV))
        println("Serving ${contentRoot.path} on port $port")
        embeddedServer(Netty, port) {
            machinaWebModule(contentRoot)
        }.start(wait = true)
    }

    fun resolvePort(property: String?, env: String?): Int {
        val configured = firstConfigured(property, env) ?: return DEFAULT_PORT
        return configured.trim().toIntOrNull()?.takeIf { it in 1..65535 }
            ?: throw IllegalArgumentException("Invalid web server port: '$configured'")
    }

    fun resolveContentRoot(property: String?, env: String?): File =
        File(firstConfigured(property, env) ?: "").absoluteFile.normalize()

    private fun firstConfigured(property: String?, env: String?): String? =
        property?.takeIf { it.isNotBlank() } ?: env?.takeIf { it.isNotBlank() }
}
