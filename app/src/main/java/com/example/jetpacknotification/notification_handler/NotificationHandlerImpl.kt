package com.example.jetpacknotification.notification_handler

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import androidx.core.app.RemoteInput
import com.example.jetpacknotification.R
import com.example.jetpacknotification.utils.Constants

class NotificationHandlerImpl(private val context: Context) : NotificationHandler {
    private var notificationManager: NotificationManager = context.getSystemService(
        Context.NOTIFICATION_SERVICE
    ) as NotificationManager

    private fun showNotification(
        notificationId: Int = 0,
        channelId: String,
        builder: NotificationCompat.Builder.() -> Notification,
    ) {
        val notification = NotificationCompat
            .Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .builder()

        notificationManager.notify(notificationId, notification)
    }

    override fun createChannel(id: String, name: String, importance: Int) {
        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
            && notificationManager.getNotificationChannel(id) == null
        ) {
            val channel = NotificationChannel(
                id,
                name,
                importance
            )
            notificationManager.createNotificationChannel(channel)
        }
    }

    override fun deleteChannel(id: String) {
        notificationManager.deleteNotificationChannel(id)
    }

    override fun showBasicNotification(
        notificationId: Int,
        channelId: String,
        title: String,
        content: String,
    ) {
        showNotification(notificationId, channelId) {
            this.setContentTitle(title)
                .setContentText(content)
                .build()
        }
    }

    override fun showBigTextNotification(
        notificationId: Int,
        channelId: String,
        title: String,
        content: String,
    ) {
        val rv = RemoteViews(context.packageName, R.layout.big_text_notification)
        rv.setTextViewText(R.id.big_text_content, content)

        showNotification(
            notificationId,
            channelId
        ) {
            this.setContentTitle(title)
                .setCustomBigContentView(rv)
                .build()
        }
    }

    override fun showBigPictureNotifiation(
        notificationId: Int,
        channelId: String,
        title: String,
        bitmap: Bitmap,
    ) {
        val rv = RemoteViews(context.packageName, R.layout.big_image_notification)
        rv.setImageViewBitmap(R.id.big_image_content, bitmap)

        showNotification(
            notificationId,
            channelId
        ) {
            this.setContentTitle(title)
                .setCustomBigContentView(rv)
                .build()
        }
    }

    override fun <T: BroadcastReceiver> showDirectReplyNotification(
        notificationId: Int,
        channelId: String,
        title: String,
        replyLabel: String,
        receiver: Class<T>,
        actionText: String
    ) {
        val remoteInput: RemoteInput = RemoteInput.Builder(Constants.DIRECT_REPLY_KEY)
            .build()

        val replyIntent = Intent(context, receiver::class.java).apply {
            putExtra("notification_id", notificationId)
            putExtra("channel_id", channelId)
        }

        val replyPendingIntent: PendingIntent =
            PendingIntent.getBroadcast(
                context,
                notificationId,
                replyIntent,
                PendingIntent.FLAG_MUTABLE
            )

        val action: NotificationCompat.Action =
            NotificationCompat.Action.Builder(
                android.R.drawable.ic_menu_send,
                actionText,
                replyPendingIntent
            ).addRemoteInput(remoteInput).build()

        showNotification(
            notificationId,
            channelId
        ) {
            this.setContentTitle(title)
                .addAction(action)
                .build()
        }
    }

    override fun showMessagingStyleNotification(
        notificationId: Int,
        channelId: String,
    ) {
    }

    override fun showProgressNotification(
        notificationId: Int,
        channelId: String,
    ) {
    }
}

object NotificationHandler_ {
    private fun showNotification(
        context: Context,
        builder: NotificationCompat.Builder.() -> Notification,
    ) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
            && notificationManager.getNotificationChannel("channel_id") == null
        ) {
            val notificationChannel = NotificationChannel(
                "channel_id",
                "General Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            )

            notificationManager.createNotificationChannel(notificationChannel)
        }

        val notification = NotificationCompat.Builder(context, "channel_id")
            .builder()

        notificationManager.notify(0, notification)
    }

    fun showBasic(context: Context, title: String, content: String) {
        showNotification(context) {
            this.setContentTitle(title)
                .setContentText(content)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .build()
        }
    }
}