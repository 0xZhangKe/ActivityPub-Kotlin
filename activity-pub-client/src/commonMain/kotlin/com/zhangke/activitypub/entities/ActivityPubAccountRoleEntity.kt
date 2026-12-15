package com.zhangke.activitypub.entities

import kotlinx.serialization.Serializable

@Serializable
data class ActivityPubAccountRoleEntity(
    val id: String,
    val name: String,
    val color: String,
)
