package com.web.server

import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.plugins.*
import io.ktor.server.routing.*
import java.io.File

/**
 * Routes, with every static folder resolved under [contentRoot]:
 *  - `/fxml/...`   -> `fxml/`
 *  - `/images/...` -> `images/`
 *  - `/npcs/...`   -> `npcs/` (NPC home pages shown by the client's in-game browser,
 *                     e.g. `/npcs/whois/whois-one.html` for the 1.1.1.1 whois NPC)
 */
fun io.ktor.server.application.Application.machinaWebModule(contentRoot: File) {
    install(ContentNegotiation) {
        json()
    }
    routing {
        for (folder in listOf("fxml", "images", "npcs")) {
            static(folder) {
                staticRootFolder = contentRoot
                files(folder)
            }
        }

        post("assets") {

        }
    }
}
