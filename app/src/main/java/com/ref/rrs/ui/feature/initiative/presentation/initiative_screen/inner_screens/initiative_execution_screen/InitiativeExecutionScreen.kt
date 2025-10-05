package com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_execution_screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun InitiativeExecutionScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Initiative Execution"
        )
    }
}

@Preview
@Composable
private fun PreviewInitiativeExecutionScreen() {

}