package com.zhangke.activitypub.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ActivityPubAccountStateEntity(
    val functional: Boolean = false,
    val confirmed: Boolean = false,
    val approved: Boolean = false,
    val error: String? = null,
    @SerialName("error_code")
    val errorCode: String? = null,
)
