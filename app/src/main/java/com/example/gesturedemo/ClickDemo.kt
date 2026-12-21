package com.example.gesturedemo

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ClickDemo(modifier: Modifier = Modifier) {

    var colorState by remember { mutableStateOf(true) }

    val bgColor = if (colorState) {
        Color.Blue
    } else {
        Color.DarkGray
    }

    val clickHandler = {
        colorState = !colorState
    }

    Box(
        modifier = modifier
            .clickable { clickHandler() }
            .background(bgColor)
            .size(100.dp)
    )
}