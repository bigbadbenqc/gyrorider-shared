package com.unihorn.shared.ui

import androidx.compose.ui.graphics.Color

/** Couleurs d'un écran GyroRider (thème clair ou sombre). */
data class Palette(
    val bg: Color,
    val surface: Color,
    val surface2: Color,
    val line: Color,
    val fg: Color,
    val muted: Color,
    val primary: Color,
    val primaryInk: Color,
    val danger: Color = Color(0xFFB4534B),
)

