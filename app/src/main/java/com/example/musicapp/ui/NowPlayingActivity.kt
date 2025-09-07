package com.example.musicapp.ui

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.musicapp.R
import com.example.musicapp.utils.MusicPlayerManager

class NowPlayingActivity : AppCompatActivity() {
    private lateinit var songImage: ImageView
    private lateinit var songTitle: TextView
    private lateinit var seekBar: SeekBar
    private lateinit var txtDuration: TextView
    private lateinit var btnback : ImageView
    private lateinit var btnplaypause : ImageView
    private lateinit var textdiscriptionartist : TextView
    private lateinit var textnameartistmoreinf : TextView
    private lateinit var lyrics : TextView
    private lateinit var name : TextView
    private lateinit var namekhampha : TextView
    private lateinit var follower : TextView


    private lateinit var btnnext :ImageView
    private lateinit var btnprevious : ImageView
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_now_playing)


        songImage = findViewById(R.id.img_album_artnowplaying)
        songTitle = findViewById(R.id.text_song_titlenowplaying)
        seekBar = findViewById(R.id.seekBarnowplaying)
        btnback=findViewById(R.id.btn_back)
        txtDuration = findViewById(R.id.text_total_timenowplaying)
        btnplaypause=findViewById(R.id.btn_play_pause)
        btnnext=findViewById(R.id.btn_next)
        btnprevious=findViewById(R.id.btn_prev)
        name=findViewById(R.id.text_artist_namenowplaying)
        textnameartistmoreinf=findViewById(R.id.text_name_artistnowplaying)
        textdiscriptionartist=findViewById(R.id.text_artist_description)
        lyrics=findViewById(R.id.lyricsnowplaying)
        namekhampha=findViewById(R.id.namekhampha)
        follower=findViewById(R.id.luotfollow)





        val title = intent.getStringExtra("song_name")
        val imageUrl = intent.getStringExtra("song_image")
        lyrics.text=intent.getStringExtra( "lyrics")
        name.text=intent.getStringExtra("name")
        textdiscriptionartist.text=intent.getStringExtra("discription")
        textnameartistmoreinf.text = "Khám phá thêm về " + (title ?: "nghệ sĩ")
        namekhampha=name
        follower.text=intent.getStringExtra("follower") + "người theo dõi"






        songTitle.text = title
        Glide.with(this).load(imageUrl).into(songImage)

        val duration = MusicPlayerManager.getDuration()
        seekBar.max = duration
        txtDuration.text = formatDuration(duration)

        handler.post(updateSeekBarRunnable)

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    MusicPlayerManager.seekTo(progress)


                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        btnback.setOnClickListener(View.OnClickListener {
            finish()
        })
        btnplaypause.setOnClickListener(View.OnClickListener {
            if (MusicPlayerManager.isPlaying()){
                MusicPlayerManager.pause()
                btnplaypause.setImageResource(R.drawable.pause)
            }else{
                MusicPlayerManager.currentSong?.let { it1 -> MusicPlayerManager.resume() }
                btnplaypause.setImageResource(R.drawable.play)
            }

        })
        btnnext.setOnClickListener(View.OnClickListener {
            MusicPlayerManager.forward10Seconds()

        })
        btnprevious.setOnClickListener(View.OnClickListener {
            MusicPlayerManager.rewind10Seconds()
        })
        MusicPlayerManager.onSongCompletedListener = {
            runOnUiThread {
                btnplaypause.setImageResource(R.drawable.pause)


            }
        }

    }
    private val updateSeekBarRunnable = object : Runnable {
        override fun run() {
            seekBar.progress = MusicPlayerManager.getCurrentPosition()
            txtDuration.text = formatDuration(MusicPlayerManager.getCurrentPosition())  // Cập nhật thời gian đang phát
            handler.postDelayed(this, 1000)
        }
    }

    private fun formatDuration(duration: Int): String {
        val minutes = duration / 1000 / 60
        val seconds = (duration / 1000) % 60
        return String.format("%02d:%02d", minutes, seconds)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateSeekBarRunnable)
    }

}