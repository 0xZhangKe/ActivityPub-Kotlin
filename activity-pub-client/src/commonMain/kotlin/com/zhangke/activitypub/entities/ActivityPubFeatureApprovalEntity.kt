package com.zhangke.activitypub.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ActivityPubFeatureApprovalEntity(
    val automatic: List<String> = emptyList(),
    val manual: List<String> = emptyList(),
    @SerialName("current_user")
    val currentUser: String = "unknown",
)
