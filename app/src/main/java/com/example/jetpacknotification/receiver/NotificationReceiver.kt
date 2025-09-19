package com.example.jetpacknotification.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.RemoteInput
import com.example.jetpacknotification.utils.Constants

class NotificationReceiver: BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {
        val replyText = RemoteInput.getResultsFromIntent(p1)
            ?.getCharSequence(Constants.DIRECT_REPLY_KEY)

        val notificationId = p1?.getIntExtra("notification_id", 0)
        val channelId = p1?.getStringExtra("channel_id")

        Log.e("REPLY", replyText.toString())
    }
}