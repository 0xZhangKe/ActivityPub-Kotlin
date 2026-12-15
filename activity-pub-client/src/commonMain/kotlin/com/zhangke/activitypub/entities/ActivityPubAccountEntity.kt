package com.zhangke.activitypub.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Created by ZhangKe on 2022/12/13.
 */
@Serializable
data class ActivityPubAccountEntity(
    val id: String,
    val username: String,
    val acct: String,
    @SerialName("display_name")
    val displayName: String = "",
    val locked: Boolean = false,
    val bot: Boolean = false,
    val discoverable: Boolean = false,
    val group: Boolean = false,
    @SerialName("created_at")
    val createdAt: String = "",
    val note: String = "",
    val url: String = "",
    val avatar: String = "",
    @SerialName("avatar_static")
    val avatarStatic: String = "",
    val header: String = "",
    @SerialName("header_static")
    val headerStatic: String = "",
    @SerialName("followers_count")
    val followersCount: Int = 0,
    @SerialName("following_count")
    val followingCount: Int = 0,
    @SerialName("statuses_count")
    val statusesCount: Int = 0,
    @SerialName("last_status_at")
    val lastStatusAt: String = "",
    val fields: List<ActivityPubField> = emptyList(),
    val emojis: List<ActivityPubCustomEmojiEntity> = emptyList(),
    val source: ActivityPubAccountSourceEntity? = null,
    val role: ActivityPubRoleEntity? = null,
    val roles: List<ActivityPubAccountRoleEntity>? = null,
    val uri: String? = null,
    @SerialName("avatar_description")
    val avatarDescription: String? = null,
    @SerialName("header_description")
    val headerDescription: String? = null,
    val indexable: Boolean? = null,
    val noindex: Boolean? = null,
    val moved: ActivityPubAccountEntity? = null,
    val memorial: Boolean = false,
    val suspended: Boolean = false,
    val limited: Boolean = false,
    @SerialName("hide_collections")
    val hideCollections: Boolean? = null,
    @SerialName("show_media")
    val showMedia: Boolean? = null,
    @SerialName("show_media_replies")
    val showMediaReplies: Boolean? = null,
    @SerialName("show_featured")
    val showFeatured: Boolean? = null,
    @SerialName("feature_approval")
    val featureApproval: ActivityPubFeatureApprovalEntity? = null,
    @SerialName("invalid_handle")
    val invalidHandle: Boolean = false,
    val state: ActivityPubAccountStateEntity? = null,
    @SerialName("mute_expires_at")
    val muteExpiresAt: String? = null,
)
