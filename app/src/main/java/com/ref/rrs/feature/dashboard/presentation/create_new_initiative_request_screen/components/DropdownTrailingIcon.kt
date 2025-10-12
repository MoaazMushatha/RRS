package com.ref.rrs.feature.dashboard.presentation.create_new_initiative_request_screen.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.ArrowDropUp
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import com.ref.rrs.ui.theme.RrsOrangeDark

@Composable
fun DropdownTrailingIcon(expanded: Boolean) {
    Icon(
        imageVector = if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
        contentDescription = if (expanded) "Collapse" else "Expand",
        tint = RrsOrangeDark
    )
}