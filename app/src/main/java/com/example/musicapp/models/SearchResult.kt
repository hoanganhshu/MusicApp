import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataSong


sealed class SearchResult {
    data class SongItem(val song: DataSong) : SearchResult()
    data class AlbumItem(val album: DataPopularAlbum) : SearchResult()
    data class ArtistItem(val artist: DataPopularArtist) : SearchResult()
    data class RadioItem(val radio: DataPopularRadio) : SearchResult()
}
