package com.ptr.aboutme.desktop

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.ptr.aboutme.App

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "About Me",
        state = rememberWindowState(width = 480.dp, height = 820.dp),
    ) {
        App()
    }
}
