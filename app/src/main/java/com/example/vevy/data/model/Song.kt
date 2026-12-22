package com.example.vevy.data.model

import android.graphics.Bitmap
import android.net.Uri

data class Song(
    val uri: Uri?,
    val title: String?,
    val artist: String?,
    val album: Album?,
    val duration: Int?,
    val cover: Bitmap?
)
