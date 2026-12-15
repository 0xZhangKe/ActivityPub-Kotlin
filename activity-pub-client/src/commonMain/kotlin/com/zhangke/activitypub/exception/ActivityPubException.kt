package com.zhangke.activitypub.exception

import com.zhangke.activitypub.entities.ActivityPubErrorEntry
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

sealed class ActivityPubHttpException(
    /** The HTTP response status, or null for exceptions constructed without a response. */
    val statusCode: Int?,
    val errorEntry: ActivityPubErrorEntry?,
    errorMessage: String?,
) : RuntimeException(errorEntry?.error ?: errorMessage, null) {

    class ServerInternalException(
        errorEntry: ActivityPubErrorEntry?,
        errorMessage: String? = null,
        statusCode: Int?,
    ) : ActivityPubHttpException(statusCode, errorEntry, errorMessage) {
        constructor(errorEntry: ActivityPubErrorEntry?, errorMessage: String?) :
            this(errorEntry, errorMessage, null)
    }

    class RequestIllegalException(
        errorEntry: ActivityPubErrorEntry?,
        errorMessage: String? = null,
        statusCode: Int?,
    ) : ActivityPubHttpException(statusCode, errorEntry, errorMessage) {
        constructor(errorEntry: ActivityPubErrorEntry?, errorMessage: String?) :
            this(errorEntry, errorMessage, null)
    }

    class UnauthorizedException(
        errorEntry: ActivityPubErrorEntry?,
        errorMessage: String? = null,
        statusCode: Int?,
    ) : ActivityPubHttpException(statusCode, errorEntry, errorMessage) {
        constructor(errorEntry: ActivityPubErrorEntry?, errorMessage: String?) :
            this(errorEntry, errorMessage, null)
    }

    class ForbiddenException(errorEntry: ActivityPubErrorEntry?, errorMessage: String? = null) :
        ActivityPubHttpException(403, errorEntry, errorMessage)

    class NotFoundException(errorEntry: ActivityPubErrorEntry?, errorMessage: String? = null) :
        ActivityPubHttpException(404, errorEntry, errorMessage)

    class TooManyRequestsException(errorEntry: ActivityPubErrorEntry?, errorMessage: String? = null) :
        ActivityPubHttpException(429, errorEntry, errorMessage)

    class UnexpectedStatusException(errorEntry: ActivityPubErrorEntry?, statusCode: Int) :
        ActivityPubHttpException(statusCode, errorEntry, null)
}

internal suspend fun handleErrorResponseToException(response: HttpResponse): ActivityPubHttpException {
    val code = response.status.value
    val errorEntry = if (!response.status.isSuccess()) {
        runCatching {
            response.body<ActivityPubErrorEntry>()
        }.getOrNull()
    } else null
    return when (code) {
        401, 422 -> ActivityPubHttpException.UnauthorizedException(errorEntry, statusCode = code)
        403 -> ActivityPubHttpException.ForbiddenException(errorEntry)
        404 -> ActivityPubHttpException.NotFoundException(errorEntry)
        429 -> ActivityPubHttpException.TooManyRequestsException(errorEntry)
        in 400..499 -> ActivityPubHttpException.RequestIllegalException(errorEntry, statusCode = code)
        in 500..599 -> ActivityPubHttpException.ServerInternalException(errorEntry, statusCode = code)
        else -> ActivityPubHttpException.UnexpectedStatusException(errorEntry, statusCode = code)
    }
}
