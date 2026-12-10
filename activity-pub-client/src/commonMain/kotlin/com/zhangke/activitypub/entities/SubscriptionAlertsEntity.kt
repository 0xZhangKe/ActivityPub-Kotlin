package com.zhangke.activitypub.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class SubscriptionAlertsEntity(
    val mention: Boolean = false,
    val status: Boolean = false,
    val reblog: Boolean = false,
    val follow: Boolean = false,
    @SerialName("follow_request")
    val followRequest: Boolean = false,
    val favourite: Boolean = false,
    val poll: Boolean = false,
    val update: Boolean = false,
    val quote: Boolean = false,
    @SerialName("quoted_update")
    val quotedUpdate: Boolean = false,
    @SerialName("admin.sign_up")
    val adminSignUp: Boolean = false,
    @SerialName("admin.report")
    val adminReport: Boolean = false,
)
