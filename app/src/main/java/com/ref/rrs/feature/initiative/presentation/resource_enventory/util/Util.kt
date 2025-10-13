package com.ref.rrs.feature.initiative.presentation.resource_enventory.util

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import java.time.format.DateTimeFormatter
import kotlin.math.abs

object Util {
    val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")

    fun colorForString(key: String): Color {
        val h = abs(key.hashCode()) % 360
        val hue = h.toFloat()
        val r = ((hue * 37) % 255).toInt()
        val g = ((hue * 73) % 255).toInt()
        val b = ((hue * 109) % 255).toInt()
        return Color(r, g, b)
    }

    fun readableTextColor(bg: Color): Color = if (bg.luminance() > 0.5) Color.Black else Color.White
}