package com.zhangke.activitypub.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ActivityPubAccountSourceEntity(
    /**
     * The default post privacy to be used for new statuses.
     * Enum of:
     * public = Public post
     * unlisted = Unlisted post
     * private = Followers-only post
     * direct = Direct post
     */
    val privacy: String? = null,
    val sensitive: Boolean = false,
    val language: String? = null,
    val note: String = "",
    val fields: List<ActivityPubField> = emptyList(),
    @SerialName("attribution_domains")
    val attributionDomains: List<String> = emptyList(),
    @SerialName("spoiler_field")
    val spoilerField: Boolean = false,
    @SerialName("follow_requests_count")
    val followRequestsCount: Int = 0,
    @SerialName("hide_collections")
    val hideCollections: Boolean? = null,
    val discoverable: Boolean? = null,
    val indexable: Boolean? = null,
    @SerialName("quote_policy")
    val quotePolicy: String? = null,
)
