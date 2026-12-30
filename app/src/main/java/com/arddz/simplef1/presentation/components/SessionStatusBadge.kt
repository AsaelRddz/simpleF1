package com.arddz.simplef1.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arddz.simplef1.presentation.theme.SimpleF1Theme
import com.arddz.simplef1.presentation.theme.TeamFerrari

@Composable
fun SessionStatusBadge(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = modifier
            .border(
                1.dp,
                color = TeamFerrari.copy(alpha = 0.15f),
                shape = CircleShape
            )
            .background(color = colors.secondaryContainer, shape = CircleShape)
            .padding(horizontal = 10.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .background(TeamFerrari, CircleShape)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            "RACE · FINAL",
            color = colors.secondary,
            fontSize = 11.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.55.sp
        )
    }
}

@Preview(widthDp = 360, heightDp = 64, showBackground = true)
@Composable
fun SessionStatusBadgePreview(modifier: Modifier = Modifier) {
    SimpleF1Theme {
        SessionStatusBadge(modifier = modifier)
    }
}
