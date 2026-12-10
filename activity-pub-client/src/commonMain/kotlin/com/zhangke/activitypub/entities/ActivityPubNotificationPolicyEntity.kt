package com.zhangke.activitypub.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ActivityPubNotificationPolicyEntity(
    @SerialName("for_not_following") val forNotFollowing: String,
    @SerialName("for_not_followers") val forNotFollowers: String,
    @SerialName("for_new_accounts") val forNewAccounts: String,
    @SerialName("for_private_mentions") val forPrivateMentions: String,
    @SerialName("for_limited_accounts") val forLimitedAccounts: String,
    val summary: SummaryEntity,
) {

    @Serializable
    data class SummaryEntity(
        @SerialName("pending_requests_count") val pendingRequestsCount: Int,
        @SerialName("pending_notifications_count") val pendingNotificationsCount: Int,
    )
}
