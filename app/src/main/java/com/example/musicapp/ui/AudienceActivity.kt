package com.example.musicapp.ui

import DataComment
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.R
import com.example.musicapp.agora.AgoraManager
import com.example.musicapp.models.UserModel
import kotlinx.coroutines.launch

class AudienceActivity : AppCompatActivity() {
    private val liveStreamModel = LiveStreamModel()

    private lateinit var agoraManager : AgoraManager
    private lateinit var recyclerView : RecyclerView
    private lateinit var btnSend : ImageView
    private lateinit var btnback : ImageView
    private lateinit var edtMessage : TextView
    private val comments = mutableListOf<DataComment>()
    private lateinit var commentAdapter: CommentAdapter
    private var userModel: UserModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_audience)
        btnSend=findViewById(R.id.btnSend)
        recyclerView=findViewById(R.id.recyclerComments)
        edtMessage=findViewById(R.id.editCommentAudience)
        btnback=findViewById(R.id.btnLeaveAudience)
        agoraManager = AgoraManager(this, "f5eb3b60dfca47ff908fa89c6dfca580")
        userModel = UserModel.get(this)

        val idroom = intent.getStringExtra("idroom") ?: ""

        lifecycleScope.launch {
            liveStreamModel.listenComments(idroom, { newComment ->
                runOnUiThread {
                    commentAdapter.addComment(newComment)
                    recyclerView.scrollToPosition(comments.size - 1)
                }
            }, lifecycleScope)
        }
        btnback.setOnClickListener(View.OnClickListener {
            agoraManager.leaveChannel()

        })
        val remoteContainer = findViewById<FrameLayout>(R.id.agora_remote_video)
        agoraManager.setupRemoteVideo(remoteContainer, uid=0)
        agoraManager.joinLiveStream(token = null, channelName = idroom, uid = 0)





        btnSend.setOnClickListener {
            val message = edtMessage.text.toString().trim()
            if (message.isNotEmpty()) {
                lifecycleScope.launch {
                    userModel?.let { it1 ->
                        liveStreamModel.sendComment(
                            idroom,
                            userName = it1.displayname,
                            message = message
                        )
                    }
                }
                edtMessage.text=""
            }
        }
    }

}