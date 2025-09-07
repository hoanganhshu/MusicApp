package com.example.musicapp

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.preference.PreferenceManager
import com.example.musicapp.models.UserModel
import com.example.musicapp.ui.login.SignInActivity

class SettingsFragment : Fragment() {

    private val REQ_POST_NOTIFICATIONS = 2001
    private val CHANNEL_ID = "music_channel_settings"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_settings, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val accountItem = view.findViewById<LinearLayout>(R.id.item_account)
        val playbackItem = view.findViewById<LinearLayout>(R.id.item_playback)
        val notificationsItem = view.findViewById<LinearLayout>(R.id.item_notifications)
        val aboutItem = view.findViewById<LinearLayout>(R.id.item_about)


        accountItem.setOnClickListener {
            val user = UserModel.get(requireContext())
            if (user != null) {
                Toast.makeText(requireContext(), "Bạn đang đăng nhập: ${user.displayname}", Toast.LENGTH_SHORT).show()

            } else {
                startActivity(Intent(requireContext(), SignInActivity::class.java))
            }
        }


        playbackItem.setOnClickListener {
            val prefs = PreferenceManager.getDefaultSharedPreferences(requireContext())
            val current = prefs.getBoolean("autoplay", true)
            prefs.edit().putBoolean("autoplay", !current).apply()
            Toast.makeText(
                requireContext(),
                if (!current) "Đã bật phát liên tục" else "Đã tắt phát liên tục",
                Toast.LENGTH_SHORT
            ).show()
        }

        // --- Notifications ---
        notificationsItem.setOnClickListener {
            val prefs = PreferenceManager.getDefaultSharedPreferences(requireContext())
            val enabled = prefs.getBoolean("notifications", true)

            if (!enabled) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    if (ContextCompat.checkSelfPermission(
                            requireContext(),
                            Manifest.permission.POST_NOTIFICATIONS
                        ) != PackageManager.PERMISSION_GRANTED
                    ) {
                        requestPermissions(
                            arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                            REQ_POST_NOTIFICATIONS
                        )
                    } else {
                        enableNotifications(prefs)
                    }
                } else {
                    enableNotifications(prefs)
                }
            } else {
                prefs.edit().putBoolean("notifications", false).apply()
                val nm = requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                nm.cancelAll()
                Toast.makeText(requireContext(), "Thông báo đã tắt", Toast.LENGTH_SHORT).show()
            }
        }

        // --- About ---
        aboutItem.setOnClickListener {
            startActivity(Intent(requireContext(), AboutActivity::class.java))
        }
    }

    private fun enableNotifications(prefs: android.content.SharedPreferences) {
        createNotificationChannelIfNeeded()
        prefs.edit().putBoolean("notifications", true).apply()
        Toast.makeText(requireContext(), "Thông báo đã bật", Toast.LENGTH_SHORT).show()
    }

    private fun createNotificationChannelIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val nm = requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Music playback",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Kênh thông báo cho phát nhạc"
            }
            nm.createNotificationChannel(channel)
        }
    }
}
