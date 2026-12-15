[![Maven Central](https://img.shields.io/maven-central/v/io.github.0xzhangke/activity-pub-client)](https://central.sonatype.com/artifact/io.github.0xzhangke/activity-pub-client)

## ActivityPub-Kotlin

Kotlin version of the ActivityPub protocol client SDK, used to communicate with the ActivityPub
server.
Support Kotlin Multiplatform.

## Usage

```kotlin
    val client = ActivityPubClient(
        baseUrl = "${baseUrl}/",
        engine = httpClientEngine,
        json = globalJson,
        tokenProvider = tokenProvider,
        onAuthorizeFailed = {

        },
    )
    client.searchRepo.query("kotlin")
```

### Handling HTTP errors

Read the original HTTP status from the failed `Result`, even when the error body
is empty or cannot be decoded. A failure before a response arrives, such as a
connection timeout, has no HTTP status.

You can also match these `ActivityPubHttpException` subclasses in `onFailure`.

| HTTP status | Exception |
| --- | --- |
| 403 | `ForbiddenException` |
| 404 | `NotFoundException` |
| 429 | `TooManyRequestsException` |

```kotlin
import com.zhangke.activitypub.exception.ActivityPubHttpException

client.searchRepo.query("kotlin").onFailure { error ->
    val statusCode = (error as? ActivityPubHttpException)?.statusCode
    when (statusCode) {
        401 -> println("Authentication required")
        422 -> println("Unprocessable request")
        null -> println(error.message)
        else -> println("HTTP $statusCode")
    }
}
```

### Add Dependency
```kts
implementation("io.github.0xzhangke:activity-pub-client:1.0.0")
```

## Publish

```
./gradlew publishAllPublicationsToMavenCentralRepository
```
