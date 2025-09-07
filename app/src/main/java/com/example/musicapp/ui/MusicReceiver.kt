package com.example.musicapp.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class MusicReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            MusicNotificationManager.ACTION_PLAY -> {
                MusicPlayerManager.resume()
                MusicNotificationManager.showNotification(
                    context,
                    true,
                    MusicPlayerManager.currentSong?.name_song ?: "Bài hát",
                    "Đang phát"
                )
            }

            MusicNotificationManager.ACTION_PAUSE -> {
                MusicPlayerManager.pause()
                MusicNotificationManager.showNotification(
                    context,
                    false,
                    MusicPlayerManager.currentSong?.name_song ?: "Bài hát",
                    "Đang tạm dừng"
                )
            }

            MusicNotificationManager.ACTION_NEXT -> {

            }

            MusicNotificationManager.ACTION_PREV -> {

            }
        }
    }
}
