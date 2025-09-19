package com.example.jetpacknotification

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationManager
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import com.example.jetpacknotification.notification_handler.NotificationHandler
import com.example.jetpacknotification.receiver.NotificationReceiver
import com.example.jetpacknotification.ui.theme.JetpackNotificationTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("ServiceCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackNotificationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val context = LocalContext.current
                    val notification = remember {
                        NotificationHandler.getInstance(context)
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Button(
                            onClick = {
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    ActivityCompat.requestPermissions(
                                        this@MainActivity,
                                        arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                                        0
                                    )
                                }
                            }
                        ) {
                            Text("Request Permission")
                        }

                        Button(
                            onClick = {
                                notification.createChannel(
                                    id = "big_text",
                                    name = "Big Text Notification",
                                    importance = NotificationManager.IMPORTANCE_HIGH
                                )
                                notification.showBigTextNotification(
                                    channelId = "big_text",
                                    title = "Big Text Notifiation",
                                    content = "Lorem Ipsum Dolor Amet Lorem Ipsum Dolor Amet Lorem Ipsum Dolor Amet Lorem Ipsum Dolor Amet Lorem Ipsum Dolor Amet Lorem Ipsum Dolor Amet Lorem Ipsum Dolor Amet"
                                )
                            }
                        ) {
                            Text("Show Big Text Notification")
                        }

                        Button(
                            onClick = {
                                notification.createChannel(
                                    id = "big_picture",
                                    name = "Big Picture Notification",
                                    importance = NotificationManager.IMPORTANCE_HIGH
                                )
                                notification.showBigPictureNotifiation(
                                    channelId = "big_picture",
                                    title = "Big Picture Notifiation",
                                    bitmap = BitmapFactory.decodeResource(
                                        context.resources,
                                        R.drawable.images
                                    )
                                )
                            }
                        ) {
                            Text("Show Big Picture Notification")
                        }

                        Button(
                            onClick = {
                                notification.createChannel(
                                    id = "inbox_style",
                                    name = "Inbox Style Notification",
                                    importance = NotificationManager.IMPORTANCE_HIGH
                                )

                                notification.showDirectReplyNotification(
                                    channelId = "inbox_style",
                                    title = "Direct Reply Notification",
                                    replyLabel = "Reply Here...",
                                    receiver = NotificationReceiver::class.java,
                                    actionText = "Reply Here..."
                                )
                            }
                        ) {
                            Text("Show Inbox Style Notification")
                        }
                    }
                }
            }
        }
    }
}
