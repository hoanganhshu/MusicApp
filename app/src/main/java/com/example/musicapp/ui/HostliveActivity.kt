package com.example.musicapp.ui

import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicapp.R
import com.example.musicapp.agora.AgoraManager
import de.hdodenhof.circleimageview.CircleImageView
import kotlinx.coroutines.launch

class HostliveActivity : AppCompatActivity() {
    private lateinit var agoraManager: AgoraManager
    private lateinit var commentAdapter: CommentAdapter
    private val comments = mutableListOf<String>()
    private lateinit var buttonEnd : CircleImageView
    private lateinit var buttonChangeCamera : CircleImageView
    private lateinit var buttonBackground : CircleImageView
    private lateinit var recyclerView: RecyclerView
    private val PICK_IMAGE_REQUEST = 100
    private val liveStreamModel = LiveStreamModel()
    private val PERMISSION_REQ_ID = 22
    private val REQUESTED_PERMISSIONS = arrayOf(
        android.Manifest.permission.RECORD_AUDIO,
        android.Manifest.permission.CAMERA
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hostlive)


        if (!checkPermissions()) {
            ActivityCompat.requestPermissions(this, REQUESTED_PERMISSIONS, PERMISSION_REQ_ID)
        } else {
            initAgora()
        }



        buttonEnd=findViewById(R.id.btnEndLiveStream)
        buttonBackground=findViewById(R.id.btnBackgroundLiveStream)
        buttonChangeCamera=findViewById(R.id.btnSwitchLiveStream)
        recyclerView=findViewById(R.id.recyclerComments)
        val idroom = intent.getStringExtra("idroom") ?: ""




        buttonBackground.setColorFilter(
            ContextCompat.getColor(this, R.color.white),
            android.graphics.PorterDuff.Mode.SRC_IN
        )
        buttonChangeCamera.setColorFilter(
            ContextCompat.getColor(this, R.color.white),
            android.graphics.PorterDuff.Mode.SRC_IN
        )

        val commentAdapter = CommentAdapter(mutableListOf())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = commentAdapter


        buttonEnd.setOnClickListener(View.OnClickListener {
            agoraManager.destroy()
            finish()

        })
        buttonBackground.setOnClickListener(View.OnClickListener {
            openGallery()
        })
        buttonChangeCamera.setOnClickListener(View.OnClickListener {
            agoraManager.switchCamera()
        })
        lifecycleScope.launch {
            liveStreamModel.listenComments(idroom, { newComment ->
                runOnUiThread {
                    commentAdapter.addComment(newComment)
                    recyclerView.scrollToPosition(comments.size - 1)
                }
            }, lifecycleScope)
        }








    }
    private fun checkPermissions(): Boolean {
        for (permission in REQUESTED_PERMISSIONS) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                return false
            }
        }
        return true
    }

    private fun initAgora() {
        agoraManager = AgoraManager(this, "f5eb3b60dfca47ff908fa89c6dfca580")
        agoraManager.initEngine()

        val idroom = intent.getStringExtra("idroom") ?: ""

        val localContainer = findViewById<FrameLayout>(R.id.agora_local_video)
        agoraManager.setupLocalVideo(localContainer)

        agoraManager.startLiveStream(token = null, channelName = idroom, uid = 0)
    }

    fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, PICK_IMAGE_REQUEST)
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            val imageUri = data.data
            val container = findViewById<FrameLayout>(R.id.agora_local_video)
            container.background = Drawable.createFromStream(
                contentResolver.openInputStream(imageUri!!),
                imageUri.toString()
            )
        }
    }


}
