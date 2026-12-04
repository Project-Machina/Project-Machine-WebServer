# Project-Machine-WebServer

HTTP server for Project Machina. It is meant to host login and serve game assets to `Game-Client`. It is at the initial-commit stage: a single file, `src/main/kotlin/com/web/server/Application.kt`.

## Stack
- Kotlin JVM 1.6.10, Gradle 7.2 wrapper, Kotlin DSL
- Ktor server **2.0.0-beta-1** (Netty engine, ContentNegotiation + kotlinx JSON)

## What it does today
- `embeddedServer(Netty, 8085)`
- `GET /fxml/*` serves files from a local `fxml/` directory
- `GET /images/*` serves files from a local `images/` directory
- `POST /assets` is an empty stub
- Both `fxml/` and `images/` are resolved relative to the working directory and are **gitignored**. They are local content that is not in the repo, so a fresh clone serves 404s until they are populated.

## Commands
```
./gradlew build
```
There is no `application` plugin, so `./gradlew run` does not exist. Run `com.web.server.Application.main` from the IDE, or add `application { mainClass.set("com.web.server.Application") }` to the build.

## Related repos
- `Game-Client`: `InternetModel` loads `http://localhost:8080/npcs/<page>` and `GameHttpClient` expects `GET <base>/updates` returning asset metadata (`AssetMeta`). Neither the port (8080 vs 8085) nor those routes exist here yet. Align the two when building out asset serving.
- `Game-Server`: game logic on TCP 43595. Login is currently handled there as a stub, not here.

## Notes
- Ktor 2.0.0-beta-1 predates the stable 2.x API (e.g. `static {}` was later replaced by `staticFiles`). Expect API differences when upgrading.
- Default branch is `master`.
