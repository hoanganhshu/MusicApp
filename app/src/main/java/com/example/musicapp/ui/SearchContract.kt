package com.example.musicapp.ui

import com.example.musicapp.models.DataPopularAlbum
import com.example.musicapp.models.DataPopularArtist
import com.example.musicapp.models.DataPopularRadio
import com.example.musicapp.models.DataSong

interface SearchContract {



            fun showSearchResults(songs: List<DataSong>)
            fun clearSearchResults()
            fun showSearchResultsForAlbum(songs: List<DataPopularAlbum>)
            fun showSearchResultsForRadio(songs: List<DataPopularRadio>)
            fun showSearchResultsForArtist(songs: List<DataPopularArtist>)


    }

