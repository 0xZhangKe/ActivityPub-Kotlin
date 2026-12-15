package com.zhangke.activitypub.entities

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonNames

@Serializable
data class ActivityPubField(
    val name: String,
    val value: String = "",
    @OptIn(ExperimentalSerializationApi::class)
    @SerialName("verified_at")
    @JsonNames("verifiedAt")
    val verifiedAt: String? = null,
)
