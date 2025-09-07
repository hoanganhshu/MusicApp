import kotlinx.serialization.Serializable

@Serializable
data class PlaylistSongInsert(
    val playlist_id: String,
    val song_id: Int
)
