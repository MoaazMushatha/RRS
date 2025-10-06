package com.ref.rrs.ui.feature.initiative.presentation.components

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowInsetsControllerCompat

@Composable
fun setNavigationBarColor(color: Color, darkIcons: Boolean = true) {
    val view = LocalView.current
    if(!view.isInEditMode) {
        val window = (view.context as Activity).window
        SideEffect {
            window.apply {
                navigationBarColor = color.toArgb()
                WindowInsetsControllerCompat(window, view).isAppearanceLightNavigationBars = darkIcons
            }
        }
    }
}