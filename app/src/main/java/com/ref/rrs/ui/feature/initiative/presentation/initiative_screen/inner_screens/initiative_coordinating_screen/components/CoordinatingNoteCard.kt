package com.ref.rrs.ui.feature.initiative.presentation.initiative_screen.inner_screens.initiative_coordinating_screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ref.rrs.R
import com.ref.rrs.ui.feature.initiative.domain.model.CoordinatingNote
import com.ref.rrs.ui.theme.RrsGray700
import com.ref.rrs.ui.theme.RrsGray900
import com.ref.rrs.ui.theme.RrsOrange

@Composable
fun CoordinatingNoteCard(
    modifier: Modifier = Modifier,
    note: CoordinatingNote
) {
    Column(
        modifier = modifier
            .width(220.dp)
            .height(200.dp)
            .shadow(6.dp, RoundedCornerShape(10.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            note.title,
            fontWeight = FontWeight.SemiBold,
            color = RrsGray900,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = note.summary,
            color = RrsGray700,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Text(text = note.timeAgo, color = RrsGray700, fontSize = 12.sp)
            IconButton(
                onClick = { /* open note actions */ },
                colors = IconButtonDefaults.iconButtonColors(contentColor = RrsOrange)
            ) {
                Icon(painter = painterResource(R.drawable.ic_more), contentDescription = "more")
            }
        }
    }
}