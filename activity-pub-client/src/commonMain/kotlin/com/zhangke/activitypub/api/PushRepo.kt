package com.zhangke.activitypub.api

import com.zhangke.activitypub.ActivityPubClient
import com.zhangke.activitypub.entities.SubscribePushRequestEntity
import com.zhangke.activitypub.entities.WebPushSubscriptionEntity
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject

class PushRepo(private val client: ActivityPubClient) {

    private val subscriptionUrl = "${client.baseUrl}api/v1/push/subscription"

    suspend fun subscribePush(request: SubscribePushRequestEntity): Result<WebPushSubscriptionEntity> {
        return runCatching {
            client.httpClient.post(subscriptionUrl) {
                contentType(ContentType.Application.Json)
                setBody(request)
            }.body()
        }
    }

    suspend fun getSubscription(): Result<WebPushSubscriptionEntity> {
        return runCatching {
            client.httpClient.get(subscriptionUrl).body()
        }
    }

    suspend fun updateSubscription(
        mention: Boolean? = null,
        status: Boolean? = null,
        reblog: Boolean? = null,
        follow: Boolean? = null,
        followRequest: Boolean? = null,
        favourite: Boolean? = null,
        poll: Boolean? = null,
        update: Boolean? = null,
        policy: String? = null,
        quote: Boolean? = null,
        quotedUpdate: Boolean? = null,
        adminSignUp: Boolean? = null,
        adminReport: Boolean? = null,
    ): Result<WebPushSubscriptionEntity> {
        return runCatching {
            // The server replaces the whole `data` on update, so unspecified (null)
            // values must be carried over from the current subscription.
            val current = client.httpClient.get(subscriptionUrl).body<WebPushSubscriptionEntity>()
            val currentAlerts = current.alerts
            client.httpClient.put(subscriptionUrl) {
                contentType(ContentType.Application.Json)
                setBody(
                    buildJsonObject {
                        putJsonObject("data") {
                            putJsonObject("alerts") {
                                put("mention", mention ?: currentAlerts.mention)
                                put("quote", quote ?: currentAlerts.quote)
                                put("status", status ?: currentAlerts.status)
                                put("reblog", reblog ?: currentAlerts.reblog)
                                put("follow", follow ?: currentAlerts.follow)
                                put("follow_request", followRequest ?: currentAlerts.followRequest)
                                put("favourite", favourite ?: currentAlerts.favourite)
                                put("poll", poll ?: currentAlerts.poll)
                                put("update", update ?: currentAlerts.update)
                                put("quoted_update", quotedUpdate ?: currentAlerts.quotedUpdate)
                                put("admin.sign_up", adminSignUp ?: currentAlerts.adminSignUp)
                                put("admin.report", adminReport ?: currentAlerts.adminReport)
                            }
                            put("policy", policy ?: current.policy)
                        }
                    }
                )
            }.body()
        }
    }

    suspend fun removeSubscription(): Result<JsonObject> {
        return runCatching {
            client.httpClient.delete(subscriptionUrl).body()
        }
    }
}
