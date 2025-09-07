package com.example.musicapp.utils

import RecentSongsManager
import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import com.example.musicapp.models.DataSong

object MusicPlayerManager {
    var mediaPlayer: MediaPlayer? = null
    var currentSong: DataSong? = null
    var onSongCompletedListener: (() -> Unit)? = null
    var playlist: MutableList<DataSong> = mutableListOf()
    var currentIndex: Int = -1
    private var appContext: Context? = null





    fun play(context: Context, song: DataSong, songs: List<DataSong>? = null) {
        appContext = context.applicationContext


        if (songs != null) {
            setPlaylist(songs, songs.indexOf(song))
        } else if (playlist.isNotEmpty()) {
            currentIndex = playlist.indexOf(song)
        }

        mediaPlayer?.release()
        mediaPlayer = MediaPlayer().apply {
            setAudioStreamType(AudioManager.STREAM_MUSIC)
            setDataSource(song.file_url)

            setOnPreparedListener {
                it.start()
                currentSong = song
                song.name_song?.let { it1 ->
                    MusicNotificationManager.showNotification(
                        context,
                        true,
                        it1,
                        "Đang phát"
                    )
                }
                RecentSongsManager.saveSong(context, song)
            }

            setOnCompletionListener {
                val prefs = androidx.preference.PreferenceManager.getDefaultSharedPreferences(context)
                val autoplay = prefs.getBoolean("autoplay", true)
                val repeatMode = prefs.getInt("repeatMode", 0)

                when (repeatMode) {
                    1 -> {
                        // repeat current
                        play(context, song)
                    }
                    2 -> {
                        // repeat playlist
                        playNextSong()
                    }
                    else -> {
                        if (autoplay) {
                            playNextSong()
                        } else {
                            onSongCompletedListener?.invoke()
                        }
                    }
                }
            }

            prepareAsync()
        }
    }



    fun isPlaying(): Boolean = mediaPlayer?.isPlaying == true

    fun pause() {
        mediaPlayer?.pause()
    }

    fun resume() {
        mediaPlayer?.start()
    }

    fun getDuration(): Int = mediaPlayer?.duration ?: 0

    fun getCurrentPosition(): Int = mediaPlayer?.currentPosition ?: 0

    fun seekTo(position: Int) {
        mediaPlayer?.seekTo(position)
    }
    fun forward10Seconds() {
        mediaPlayer?.let {
            val newPosition = it.currentPosition + 10_000
            if (newPosition < it.duration) {
                it.seekTo(newPosition)
            } else {
                it.seekTo(it.duration)
            }
        }
    }

    fun rewind10Seconds() {
        mediaPlayer?.let {
            val newPosition = it.currentPosition - 10_000
            if (newPosition > 0) {
                it.seekTo(newPosition)
            } else {
                it.seekTo(0)
            }
        }
    }
    fun getCurrentPositionFormatted(): String {
        val currentPosition = getCurrentPosition()
        val minutes = currentPosition / 1000 / 60
        val seconds = (currentPosition / 1000) % 60
        return String.format("%02d:%02d", minutes, seconds)
    }
    fun setPlaylist(songs: List<DataSong>, startIndex: Int = 0) {
        playlist.clear()
        playlist.addAll(songs)
        currentIndex = startIndex
    }

    fun playNextSong() {
        if (playlist.isNotEmpty()) {
            currentIndex = (currentIndex + 1) % playlist.size
            val nextSong = playlist[currentIndex]
            currentSong = nextSong
            appContext?.let { play(it, nextSong) }
        }
    }



}
