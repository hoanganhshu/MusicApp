import android.content.Context
import com.example.musicapp.models.DataSong
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object RecentSongsManager {
    private const val PREF_NAME = "recent_songs_pref"
    private const val KEY_RECENT = "recent_songs"
    private const val MAX_SIZE = 20

    fun saveSong(context: Context, song: DataSong) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val gson = Gson()


        val json = prefs.getString(KEY_RECENT, null)
        val type = object : TypeToken<MutableList<DataSong>>() {}.type
        val list: MutableList<DataSong> = if (json != null) gson.fromJson(json, type) else mutableListOf()


        list.removeAll { it.id == song.id }


        list.add(0, song)


        if (list.size > MAX_SIZE) list.removeAt(list.size - 1)

        prefs.edit().putString(KEY_RECENT, gson.toJson(list)).apply()
    }

    fun getRecentSongs(context: Context): List<DataSong> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_RECENT, null) ?: return emptyList()
        val type = object : TypeToken<List<DataSong>>() {}.type
        return Gson().fromJson(json, type)
    }
}
