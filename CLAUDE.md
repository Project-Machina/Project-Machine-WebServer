# Project-Machine-WebServer

HTTP server for Project Machina. It serves game assets and the NPC web pages shown in the client's in-game browser, and it is meant to host login later. It is small: `src/main/kotlin/com/web/server/Application.kt` (config and entry point) and `WebModule.kt` (routes).

## Stack
- Kotlin JVM 1.6.10, Gradle 7.2 wrapper, Kotlin DSL, JDK 17
- Ktor server **2.0.0-beta-1** (Netty engine, ContentNegotiation + kotlinx JSON)

## Configuration
| Setting | System property | Env var | Default |
|---|---|---|---|
| Port | `machina.web.port` | `MACHINA_WEB_PORT` | **8085** |
| Content root | `machina.web.content` | `MACHINA_WEB_CONTENT` | working directory |

The system property wins over the env var. An invalid port fails at startup.

## Routes (static folders under the content root)
- `GET /npcs/<path>` serves `npcs/<path>`. These are NPC home pages: Game-Server's `HomePageComponent` path is appended, e.g. `/npcs/whois/whois-one.html` for the 1.1.1.1 whois NPC. **This is the URL contract for the C++ client:** `http://<host>:8085/npcs/<path>`, with a configurable base URL.
- `GET /fxml/<path>` serves `fxml/`, and `GET /images/<path>` serves `images/`.
- `POST /assets` is an empty stub.
- `fxml/`, `images/` and `npcs/` are local content and are **gitignored**. A fresh clone serves 404s until they are populated.

## Commands
```
./gradlew build
./gradlew run                                    # port 8085, content = repo dir
MACHINA_WEB_PORT=18085 MACHINA_WEB_CONTENT=/some/dir ./gradlew run
```
There are deliberately no tests. Routes and config are verified by a live run: start the server and `curl` a page.

## Related repos
- `Game-Client-Cpp` (the C++ rewrite) loads NPC pages from `/npcs`.
- `Game-Client` (legacy Kotlin, not maintained) still hard-codes `http://localhost:8080/npcs/...` and will not be changed.
- `GameHttpClient` in the legacy client expected a `GET /updates` asset-metadata route. It does not exist here and was never used.
- `Game-Server`: game logic on TCP 43595. Login is currently a stub there, not here.

## Notes
- Ktor 2.0.0-beta-1 predates the stable 2.x API (e.g. `static {}` was later replaced by `staticFiles`). Expect API differences when upgrading.
- Default branch is `master`. This is a personal project: commit straight to `master`, with no PRs.
