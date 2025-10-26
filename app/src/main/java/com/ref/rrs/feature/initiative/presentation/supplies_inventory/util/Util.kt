package com.ref.rrs.feature.initiative.presentation.supplies_inventory.util

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.math.abs

object Util {
    val dateFormatter: SimpleDateFormat = SimpleDateFormat("dd M, yyyy", Locale.ROOT)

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