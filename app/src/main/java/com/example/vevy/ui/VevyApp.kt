package com.example.vevy.ui

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vevy.ui.library.Library
import com.example.vevy.ui.theme.Surface
import com.example.vevy.ui.theme.TextColor
import com.example.vevy.util.Header

@Preview
@Composable
fun VevyApp(
    modifier: Modifier = Modifier
) {
    CompositionLocalProvider(LocalContentColor provides TextColor) {
        Column(modifier = modifier.fillMaxSize()
            .background(color = Surface)) {
            Header(page = "Library")
            Library()
        }
    }
}