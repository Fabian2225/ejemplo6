package com.example.ejemplo6.ui.theme


import androidx.compose.material.MaterialTheme
import androidx.compose.material.darkColors
import androidx.compose.runtime.Composable


private val DarkColorPalette = darkColors()


@Composable
fun Ejemplo6Theme(content: @Composable () -> Unit){
    MaterialTheme(colors = DarkColorPalette){ content() }
}