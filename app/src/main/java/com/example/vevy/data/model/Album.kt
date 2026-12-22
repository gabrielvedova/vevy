package com.example.vevy.data.model

import android.graphics.Bitmap
import android.net.Uri

data class Album(
    val uri: Uri?,
    val title: String?,
    val artist: String?,
    val duration: Long?,
    val cover: Bitmap?,
    val songs: List<Song>?
)
