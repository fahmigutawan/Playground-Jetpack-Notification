package com.example.jetpacknotification.notification_handler

import android.content.BroadcastReceiver
import android.content.Context
import android.graphics.Bitmap

interface NotificationHandler {
    fun createChannel(
        id: String,
        name: String,
        importance: Int,
    )

    fun deleteChannel(id: String)

    fun showBasicNotification(
        notificationId: Int = 0,
        channelId: String,
        title: String,
        content: String,
    )

    fun showBigTextNotification(
        notificationId: Int = 0,
        channelId: String,
        title: String,
        content: String,
    )

    fun showBigPictureNotifiation(
        notificationId: Int = 0,
        channelId: String,
        title: String,
        bitmap: Bitmap,
    )

    fun <T: BroadcastReceiver> showDirectReplyNotification(
        notificationId: Int = 0,
        channelId: String,
        title: String,
        replyLabel: String,
        receiver: Class<T>,
        actionText: String = "Send",
    )

    fun showMessagingStyleNotification(notificationId: Int = 0, channelId: String)

    fun showProgressNotification(notificationId: Int = 0, channelId: String)

    companion object {
        private lateinit var _object: NotificationHandler

        fun getInstance(context: Context): NotificationHandler {
            if (!::_object.isInitialized) {
                _object = NotificationHandlerImpl(context)
            }

            return _object
        }
    }
}