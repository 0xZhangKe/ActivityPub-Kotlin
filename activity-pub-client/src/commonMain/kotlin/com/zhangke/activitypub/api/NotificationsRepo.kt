package com.zhangke.activitypub.api

import com.zhangke.activitypub.ActivityPubClient
import com.zhangke.activitypub.entities.ActivityPubNotificationPolicyEntity
import com.zhangke.activitypub.entities.ActivityPubNotificationUnreadCountEntity
import com.zhangke.activitypub.entities.ActivityPubNotificationsEntity
import de.jensklingenberg.ktorfit.http.Field
import de.jensklingenberg.ktorfit.http.FormUrlEncoded
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.Query

internal interface NotificationsApi {

    @GET("api/v1/notifications")
    suspend fun getNotifications(
        @Query("max_id") maxId: String?,
        @Query("since_id") sinceId: String?,
        @Query("min_id") minId: String?,
        /**
         * Defaults to 40 notifications. Max 80.
         */
        @Query("limit") limit: Int?,
        /**
         * Return only notifications received from the specified account.
         */
        @Query("account_id") accountId: String?,
        @Query("types[]") types: List<String>?,
        @Query("exclude_types[]") excludeTypes: List<String>?,
    ): List<ActivityPubNotificationsEntity>

    @GET("api/v1/notifications/unread_count")
    suspend fun getUnreadNotificationCount(
        @Query("limit") limit: Int?,
        @Query("account_id") accountId: String?,
        @Query("types[]") types: List<String>?,
        @Query("exclude_types[]") excludeTypes: List<String>?,
    ): ActivityPubNotificationUnreadCountEntity

    @GET("api/v2/notifications/policy")
    suspend fun getNotificationPolicy(): ActivityPubNotificationPolicyEntity

    @FormUrlEncoded
    @PATCH("api/v2/notifications/policy")
    suspend fun updateNotificationPolicy(
        @Field("for_not_following") forNotFollowing: String?,
        @Field("for_not_followers") forNotFollowers: String?,
        @Field("for_new_accounts") forNewAccounts: String?,
        @Field("for_private_mentions") forPrivateMentions: String?,
        @Field("for_limited_accounts") forLimitedAccounts: String?,
    ): ActivityPubNotificationPolicyEntity
}

class NotificationsRepo(client: ActivityPubClient) {

    private val api = client.ktorfit.createNotificationsApi()

    suspend fun getNotifications(
        maxId: String? = null,
        sinceId: String? = null,
        minId: String? = null,
        limit: Int? = null,
        accountId: String? = null,
        types: List<String>? = null,
        excludeTypes: List<String>? = null,
    ): Result<List<ActivityPubNotificationsEntity>> {
        return runCatching {
            api.getNotifications(
                maxId = maxId,
                sinceId = sinceId,
                minId = minId,
                limit = limit,
                accountId = accountId,
                types = types,
                excludeTypes = excludeTypes,
            )
        }
    }

    suspend fun getUnreadNotificationCount(
        limit: Int? = null,
        accountId: String? = null,
        types: List<String>? = null,
        excludeTypes: List<String>? = null,
    ): Result<ActivityPubNotificationUnreadCountEntity> {
        return runCatching {
            api.getUnreadNotificationCount(
                limit = limit,
                accountId = accountId,
                types = types,
                excludeTypes = excludeTypes,
            )
        }
    }

    suspend fun getNotificationPolicy(): Result<ActivityPubNotificationPolicyEntity> {
        return runCatching { api.getNotificationPolicy() }
    }

    /**
     * Each value is one of `accept`, `filter` or `drop`. Null values are left unchanged.
     */
    suspend fun updateNotificationPolicy(
        forNotFollowing: String? = null,
        forNotFollowers: String? = null,
        forNewAccounts: String? = null,
        forPrivateMentions: String? = null,
        forLimitedAccounts: String? = null,
    ): Result<ActivityPubNotificationPolicyEntity> {
        return runCatching {
            api.updateNotificationPolicy(
                forNotFollowing = forNotFollowing,
                forNotFollowers = forNotFollowers,
                forNewAccounts = forNewAccounts,
                forPrivateMentions = forPrivateMentions,
                forLimitedAccounts = forLimitedAccounts,
            )
        }
    }
}
