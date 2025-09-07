package com.example.musicapp.agora

import android.content.Context
import android.util.Log
import android.widget.FrameLayout
import io.agora.rtc2.ChannelMediaOptions
import io.agora.rtc2.Constants
import io.agora.rtc2.IRtcEngineEventHandler
import io.agora.rtc2.RtcEngine
import io.agora.rtc2.video.VideoCanvas

class AgoraManager(
    private val context: Context,
    private val appId: String
) {
    private var rtcEngine: RtcEngine? = null
    private val PERMISSION_REQ_ID = 22
    private val REQUESTED_PERMISSIONS = arrayOf(
        android.Manifest.permission.RECORD_AUDIO,
        android.Manifest.permission.CAMERA
    )


    fun initEngine() {
        try {
            rtcEngine = RtcEngine.create(context, appId, object : IRtcEngineEventHandler() {
                override fun onJoinChannelSuccess(channel: String?, uid: Int, elapsed: Int) {
                    Log.d("Agora", "Join success: $channel, uid: $uid")
                }

                override fun onUserJoined(uid: Int, elapsed: Int) {
                    Log.d("Agora", "User joined: $uid")
                }
            })

            // 🔥 Cấu hình ngay sau khi tạo engine
            rtcEngine?.setChannelProfile(Constants.CHANNEL_PROFILE_LIVE_BROADCASTING)
            rtcEngine?.setClientRole(Constants.CLIENT_ROLE_BROADCASTER)

            rtcEngine?.enableVideo()
            rtcEngine?.enableAudio()

            // ⚙️ Cấu hình chất lượng video
            val videoEncoderConfig = io.agora.rtc2.video.VideoEncoderConfiguration(
                io.agora.rtc2.video.VideoEncoderConfiguration.VD_640x360,
                io.agora.rtc2.video.VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_15,
                io.agora.rtc2.video.VideoEncoderConfiguration.STANDARD_BITRATE,
                io.agora.rtc2.video.VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT
            )
            rtcEngine?.setVideoEncoderConfiguration(videoEncoderConfig)

        } catch (e: Exception) {
            Log.e("Agora", "Init error: ${e.message}")
        }
    }


    fun startLiveStream(token: String?, channelName: String, uid: Int = 0) {
        val options = ChannelMediaOptions().apply {
            clientRoleType = Constants.CLIENT_ROLE_BROADCASTER
            channelProfile = Constants.CHANNEL_PROFILE_LIVE_BROADCASTING
        }


        rtcEngine?.joinChannel(token, channelName, uid, options)

    }

    /** 👀 Người xem (audience) */
    fun joinLiveStream(token: String?, channelName: String, uid: Int = 0) {
        val options = ChannelMediaOptions().apply {
            clientRoleType = Constants.CLIENT_ROLE_AUDIENCE
            channelProfile = Constants.CHANNEL_PROFILE_LIVE_BROADCASTING
        }
        rtcEngine?.joinChannel(token, channelName, uid, options)
    }
    fun setupLocalVideo(container: FrameLayout) {
        val surfaceView = RtcEngine.CreateRendererView(context)
        surfaceView.setZOrderMediaOverlay(true)
        container.addView(surfaceView)
        rtcEngine?.setupLocalVideo(VideoCanvas(surfaceView, VideoCanvas.RENDER_MODE_HIDDEN, 0))
        rtcEngine?.startPreview()
    }

    fun setupRemoteVideo(container: FrameLayout, uid: Int) {
        val surfaceView = RtcEngine.CreateRendererView(context)
        container.addView(surfaceView)
        rtcEngine?.setupRemoteVideo(VideoCanvas(surfaceView, VideoCanvas.RENDER_MODE_HIDDEN, uid))
    }


    /** 🔄 Chuyển từ Audience → Broadcaster (Co-host) */
    fun becomeCoHost() {
        rtcEngine?.setClientRole(Constants.CLIENT_ROLE_BROADCASTER)
        Log.d("Agora", "User switched to Co-Host (Broadcaster)")
    }

    /** ↩️ Quay lại thành khán giả */
    fun backToAudience() {
        rtcEngine?.setClientRole(Constants.CLIENT_ROLE_AUDIENCE)
        Log.d("Agora", "User switched back to Audience")
    }

    fun switchCamera() {
        rtcEngine?.switchCamera()
    }

    fun leaveChannel() {
        rtcEngine?.leaveChannel()
    }

    fun destroy() {
        try {
            rtcEngine?.leaveChannel()
            rtcEngine?.stopPreview()
            RtcEngine.destroy()      // hủy engine toàn cục
            rtcEngine = null
            Log.d("Agora", "RtcEngine destroyed successfully")
        } catch (e: Exception) {
            Log.e("Agora", "Destroy error: ${e.message}")
        }

    }
}
