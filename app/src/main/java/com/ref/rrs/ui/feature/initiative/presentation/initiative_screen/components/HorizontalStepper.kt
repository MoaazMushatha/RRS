package com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.ui.theme.RRSTheme
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange

data class Step(
    val title: String,
    val status: StepStatus,
    val onClick: (Step) -> Unit
)

enum class StepStatus { Completed, Current, Coming }

@Composable
fun HorizontalStepper(
    modifier: Modifier = Modifier,
    steps: List<Step>,
    incompleteColor: Color,
    completeColor: Color,
    titleColor: Color,
    selectedIndex: Int,
    onSelectedIndexChange: (Int) -> Unit
) {
    Row(
        modifier = modifier
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        steps.forEachIndexed { index, step ->
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        onSelectedIndexChange(index)
                        step.onClick(step)
                    },
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    when (step.status) {
                        StepStatus.Completed -> {
                            StepCircle(
                                color = completeColor
                            )
                        }

                        StepStatus.Current -> {
                            StepCircle(
                                color = incompleteColor.copy(1f),
                                borderColor = completeColor
                            )
                        }

                        StepStatus.Coming -> {
                            StepCircle(
                                color = incompleteColor
                            )
                        }
                    }
                    Spacer(
                        modifier = Modifier
                            .height(3.dp)
                            .fillMaxWidth()
                            .clip(
                                when (index) {
                                    0 -> RoundedCornerShape(topStart = 50.dp, bottomStart = 50.dp)
                                    steps.lastIndex -> RoundedCornerShape(
                                        topEnd = 50.dp,
                                        bottomEnd = 50.dp
                                    )

                                    else -> RectangleShape
                                }
                            )
                            .background(
                                if (step.status == StepStatus.Completed)
                                    completeColor
                                else
                                    incompleteColor
                            )
                    )
                }
                Text(
                    text = step.title,
                    fontSize = 12.sp,
                    color = if (step.status == StepStatus.Current || selectedIndex == index) completeColor else titleColor,
                    fontWeight = if(step.status == StepStatus.Current) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
private fun StepCircle(
    modifier: Modifier = Modifier,
    color: Color,
    borderColor: Color? = null
) {
    Box(
        modifier = modifier
            .size(20.dp)
            .clip(CircleShape)
            .border(
                width = 1.dp,
                color = borderColor ?: Color.Transparent,
                shape = CircleShape
            )
            .border(
                width = 3.dp,
                color = if (borderColor != null) Color.White else Color.Transparent,
                shape = CircleShape
            )
            .background(Color.White)
            .background(color)
    )
}

@Preview(showSystemUi = true)
@Composable
private fun PreviewHorizontalStepper() {
    RRSTheme {
        val steps = listOf(
            Step(
                title = "Born",
                status = StepStatus.Completed,
                onClick = {}
            ),
            Step(
                title = "Coordinating",
                status = StepStatus.Completed,
                onClick = {}
            ),
            Step(
                title = "Execution",
                status = StepStatus.Current,
                onClick = {}
            ),
            Step(
                title = "Report",
                status = StepStatus.Coming,
                onClick = {}
            )
        )

        var selectedIndex by remember { mutableIntStateOf(0) }

        LaunchedEffect(Unit) {
            val currentIndex = steps.indexOfFirst { it.status == StepStatus.Current }
            selectedIndex = if(currentIndex < 0) 0 else currentIndex
        }

        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            HorizontalStepper(
                modifier = Modifier
                    .fillMaxWidth(),
                steps = steps,
                incompleteColor = RrsOrange.copy(0.3f),
                completeColor = RrsOrange,
                titleColor = RrsGray900,
                selectedIndex = selectedIndex,
                onSelectedIndexChange = { selectedIndex = it }
            )
        }
    }
}