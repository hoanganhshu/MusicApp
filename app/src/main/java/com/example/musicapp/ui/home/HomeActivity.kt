package com.example.musicapp.ui.home

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.musicapp.LibraryFragment
import com.example.musicapp.R
import com.example.musicapp.RecentlyActivity
import com.example.musicapp.SettingsFragment
import com.example.musicapp.models.DataSong
import com.example.musicapp.models.UserModel
import com.example.musicapp.ui.AudienceActivity
import com.example.musicapp.ui.HomeFragment
import com.example.musicapp.ui.HostliveActivity
import com.example.musicapp.ui.NowPlayingActivity
import com.example.musicapp.ui.SearchFragment
import com.example.musicapp.ui.login.SignInActivity
import com.example.musicapp.utils.MusicPlayerManager
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.navigation.NavigationView
import com.google.firebase.database.FirebaseDatabase
import de.hdodenhof.circleimageview.CircleImageView
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.launch



class HomeActivity : AppCompatActivity() {


    private lateinit var btnAll : Button
    private lateinit var btnMusic : Button
    private lateinit var btnRadio: Button
    private lateinit var textlibrary : TextView
    private lateinit var imagebuttonSearch : ImageView
    private lateinit var imageButtonCreate : ImageView
    private lateinit var navigationView: NavigationView

    private lateinit var miniPlayerLayout: View
    private lateinit var miniPlayerImage: ImageView
    private lateinit var miniPlayerTitle: TextView
    private lateinit var btnPlayPause: ImageButton
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var avatarImage: CircleImageView
    private lateinit var bottomNavigation : BottomNavigationView
    private lateinit var userModel: UserModel



    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)
        replaceFragment(HomeFragment())

        btnAll=findViewById(R.id.buttonall)
        btnMusic=findViewById(R.id.buttonmusic)
        btnRadio=findViewById(R.id.buttonradio)
        imageButtonCreate=findViewById(R.id.icon_create_library)
        imagebuttonSearch=findViewById(R.id.icon_search_library)
        textlibrary=findViewById(R.id.textlibrary)
        miniPlayerLayout = findViewById(R.id.mini_player)
        miniPlayerImage = findViewById(R.id.img_songminiplayer)
        miniPlayerTitle = findViewById(R.id.song_titleminiplayer)
        btnPlayPause = findViewById(R.id.btn_play_pause)
        drawerLayout = findViewById(R.id.drawlayout)
        avatarImage = findViewById(R.id.avatarhome)
        bottomNavigation = findViewById(R.id.bottomnavigation)
        navigationView = findViewById(R.id.navigation_view)





        avatarImage.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_add_account -> {
                    startActivity(Intent(this, SignInActivity::class.java))
                    UserModel.clear(this)
                }
                R.id.nav_recently -> {
                    startActivity(Intent(this, RecentlyActivity::class.java))
                }
                R.id.nav_new_release -> {

                }
                R.id.nav_settings -> {
                    replaceFragment(SettingsFragment())

                }
            }

            drawerLayout.closeDrawer(GravityCompat.START) // Đóng menu sau khi click
            true
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    1001
                )
            }
        }



        btnAll.isSelected = true

        btnAll.setOnClickListener {
            btnAll.isSelected = true
            btnAll.setBackgroundColor(Color.parseColor("#1DB954"))

            btnMusic.isSelected = false
            btnRadio.isSelected = false
        }

        btnMusic.setOnClickListener {
            btnAll.isSelected = false
            btnMusic.isSelected = true
            btnRadio.isSelected = false
            btnMusic.setBackgroundColor(Color.parseColor("#1DB954"))
        }

        btnRadio.setOnClickListener {
            btnAll.isSelected = false
            btnMusic.isSelected = false
            btnRadio.isSelected = true
            btnRadio.setBackgroundColor(Color.parseColor("#1DB954"))
        }


        bottomNavigation.setOnItemSelectedListener {


            when(it.itemId){
            R.id.home -> {
                replaceFragment(HomeFragment())
                btnAll.visibility=View.VISIBLE
                btnMusic.visibility=View.VISIBLE
                btnRadio.visibility=View.VISIBLE
                textlibrary.visibility=View.GONE
                imagebuttonSearch.visibility=View.GONE
                imageButtonCreate.visibility=View.GONE
            }
            R.id.search ->{
                replaceFragment(SearchFragment())
                btnAll.visibility=View.GONE
                btnMusic.visibility=View.GONE
                btnRadio.visibility=View.GONE
                textlibrary.visibility=View.GONE
                imagebuttonSearch.visibility=View.GONE
                imageButtonCreate.visibility=View.GONE
            }
            R.id.libarary ->{
                replaceFragment(LibraryFragment())
                btnAll.visibility=View.GONE
                btnMusic.visibility=View.GONE
                btnRadio.visibility=View.GONE
                textlibrary.visibility=View.VISIBLE
                imagebuttonSearch.visibility=View.VISIBLE
                imageButtonCreate.visibility=View.VISIBLE
            }
            R.id.create -> {
                replaceFragment(LibraryFragment())
                btnAll.visibility=View.GONE
                btnMusic.visibility=View.GONE
                btnRadio.visibility=View.GONE
                textlibrary.visibility=View.VISIBLE
                imagebuttonSearch.visibility=View.VISIBLE
                imageButtonCreate.visibility=View.VISIBLE
                showCreatePlaylistBottomSheet()
            }
            else ->{

            }
        }
            true
        }
        imageButtonCreate.setOnClickListener(View.OnClickListener {

            showCreatePlaylistBottomSheet()
        })
        imagebuttonSearch.setOnClickListener(View.OnClickListener {
            replaceFragment(SearchFragment())
        })
        miniPlayerLayout.visibility = View.GONE
        miniPlayerLayout.setOnClickListener(View.OnClickListener {
            transActivity()
        })
        btnPlayPause.setOnClickListener(View.OnClickListener {
            transSate()
        })



    }



    private fun replaceFragment(fragment: Fragment){
        val fragmentManager=supportFragmentManager
        val fragmentTransaction=fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.framelayout,fragment)
        fragmentTransaction.commit()
    }
    private fun showCreatePlaylistBottomSheet() {
        val bottomSheetDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_playlist, null)
        bottomSheetDialog.setContentView(view)

        val item1=view.findViewById<LinearLayout>(R.id.createPlaylist)
        val item2 = view.findViewById<LinearLayout>(R.id.createRoom)
        val item3 = view.findViewById<LinearLayout>(R.id.joinRoom)
       item2.setOnClickListener(View.OnClickListener {
           creatRoom()

       })
        item3.setOnClickListener(View.OnClickListener {
            joinRoom()

        })
        item1.setOnClickListener(View.OnClickListener {
            createPlayList()
        })

        bottomSheetDialog.show()
    }
    private fun createPlayList() {
        val currentUser = UserModel.get(this)
        if(currentUser!=null){
        val editText = EditText(this).apply {
            hint = "Nhập tên playlist"
        }
        val supabase = createSupabaseClient(
            supabaseUrl = "https://burerdeouvzwqynmsolb.supabase.co",
            supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImJ1cmVyZGVvdXZ6d3F5bm1zb2xiIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTU1MTY5MDgsImV4cCI6MjA3MTA5MjkwOH0.jlLACizTb9do1vxP-Lfbp8XpvPycKG2KsJIvDlF4OX8"
        ) {
            install(Auth)
            install(Postgrest)
            //install other modules
        }

        AlertDialog.Builder(this)
            .setTitle("Tạo Playlist mới")
            .setView(editText)
            .setPositiveButton("Tạo") { dialog, _ ->
                val playlistName = editText.text.toString().trim()
                if (playlistName.isNotEmpty()) {

                    lifecycleScope.launch {
                        try {
                            supabase.postgrest.from("playlists")
                                .insert(
                                    mapOf(
                                        "name" to playlistName,
                                        "description" to "Playlist do bạn tạo",
                                        "image_url" to null, // có thể để null hoặc chọn ảnh
                                        "user_id" to currentUser.id // TODO: thay bằng user hiện tại
                                    )
                                )

                            Toast.makeText(this@HomeActivity, "Tạo playlist thành công!", Toast.LENGTH_SHORT).show()
                        } catch (e: Exception) {
                            e.printStackTrace()
                            Toast.makeText(this@HomeActivity, "Có lỗi xảy ra: ${e.message}", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
                dialog.dismiss()
            }
            .setNegativeButton("Hủy") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }else{
            AlertDialog.Builder(this)
                .setTitle("Thông báo")
                .setMessage("Bạn cần đăng nhập để tạo playlist.")
                .setPositiveButton("Đăng nhập") { dialog, _ ->

                    val intent = Intent(this, SignInActivity::class.java)
                    startActivity(intent)
                    dialog.dismiss()
                }
                .setNegativeButton("Hủy") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
    }}

    private fun creatRoom() {
        val currentUser = UserModel.get(this)
        if(currentUser!=null){
        val editText = EditText(this).apply {
            hint = "Nhập ID phòng livestream"
        }

        AlertDialog.Builder(this)
            .setTitle("Tạo phòng livestream")
            .setView(editText)
            .setPositiveButton("Tạo") { dialog, _ ->
                val idroom = editText.text.toString().trim()
                if (idroom.isNotEmpty()) {
                    val db = FirebaseDatabase.getInstance().getReference("rooms")
                    val roomData = mapOf(
                        "host" to currentUser.id,
                        "status" to "active"
                    )

                    db.child(idroom).setValue(roomData).addOnSuccessListener {
                        val intent = Intent(this, HostliveActivity::class.java)
                        intent.putExtra("idroom", idroom)
                        startActivity(intent)
                        dialog.dismiss()
                    }.addOnFailureListener {
                        Toast.makeText(this, "Tạo phòng thất bại!", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Vui lòng nhập ID phòng", Toast.LENGTH_SHORT).show()
                }
            }

            .show()
    }else{
            AlertDialog.Builder(this)
                .setTitle("Thông báo")
                .setMessage("Bạn cần đăng nhập để tạo playlist.")
                .setPositiveButton("Đăng nhập") { dialog, _ ->
                   
                    val intent = Intent(this, SignInActivity::class.java)
                    startActivity(intent)
                    dialog.dismiss()
                }
                .setNegativeButton("Hủy") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
    }}
    private fun joinRoom() {
        val currentUser = UserModel.get(this)
        if (currentUser != null) {
            val editText = EditText(this).apply {
                hint = "Nhập ID phòng livestream"
            }

            AlertDialog.Builder(this)
                .setTitle("Tham gia phòng livestream")
                .setView(editText)
                .setPositiveButton("Xác nhận") { dialog, _ ->
                    val idroom = editText.text.toString().trim()

                    if (idroom.isNotEmpty()) {
                        val db = FirebaseDatabase.getInstance().getReference("rooms")

                        db.child(idroom).get().addOnSuccessListener { snapshot ->
                            if (snapshot.exists()) {
                                // Phòng tồn tại -> join
                                dialog.dismiss()
                                val intent = Intent(this, AudienceActivity::class.java)
                                intent.putExtra("idroom", idroom)
                                startActivity(intent)
                            } else {
                                // Không có phòng
                                Toast.makeText(this, "Phòng không tồn tại!", Toast.LENGTH_SHORT).show()
                            }
                        }.addOnFailureListener {
                            Toast.makeText(this, "Lỗi kết nối tới server!", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this, "Vui lòng nhập ID phòng", Toast.LENGTH_SHORT).show()
                    }
                }
                .setNegativeButton("Hủy") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        } else {
            AlertDialog.Builder(this)
                .setTitle("Thông báo")
                .setMessage("Bạn cần đăng nhập để tham gia phòng.")
                .setPositiveButton("Đăng nhập") { dialog, _ ->
                    val intent = Intent(this, SignInActivity::class.java)
                    startActivity(intent)
                    dialog.dismiss()
                }
                .setNegativeButton("Hủy") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }




    fun playSong(song: DataSong) {
        MusicPlayerManager.play(this,song)

        btnPlayPause.setImageResource(R.drawable.pause)
    }

    fun transSate(){
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.pause()
                btnPlayPause.setImageResource(R.drawable.play)
            } else {
                it.start()
                btnPlayPause.setImageResource(R.drawable.pause)
            }
        }
    }
    fun transActivity(){
        val intent = Intent(this, NowPlayingActivity::class.java)
        intent.putExtra("lyrics",MusicPlayerManager.currentSong?.lyrics)
        intent.putExtra("discription",MusicPlayerManager.currentSong?.discription)
        intent.putExtra("song_name", MusicPlayerManager.currentSong?.name_song)
        intent.putExtra("song_image", MusicPlayerManager.currentSong?.image_url)


        startActivity(intent)
    }
     fun showMiniPlayer(song: DataSong) {
        miniPlayerLayout.visibility = View.VISIBLE
        miniPlayerTitle.text = song.name_song
        Glide.with(this).load(song.image_url).into(miniPlayerImage)


        btnPlayPause.setOnClickListener {

        }
    }
}





