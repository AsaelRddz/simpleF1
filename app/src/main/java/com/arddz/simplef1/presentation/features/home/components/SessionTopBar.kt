package com.arddz.simplef1.presentation.features.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arddz.simplef1.presentation.components.InfoBadge
import com.arddz.simplef1.presentation.components.SessionStatusBadge
import com.arddz.simplef1.presentation.theme.SimpleF1Theme

@Composable
fun SessionTopBar(
    modifier: Modifier = Modifier,
    grandPrixName: String = "Monaco Grand Prix",
    circuitName: String = "Circuit de Monaco",
    date: String = "24 May 2026",
    laps: String = "78 / 78 Laps"
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            InfoBadge {
                Text(text = date)
            }
        }

        Column(
            modifier = Modifier.padding(top = 2.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SessionStatusBadge()
                Text(
                    text = laps,
                    color = colors.onSurfaceVariant,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 16.sp,
                    letterSpacing = 0.sp,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFeatureSettings = "tnum"
                    )
                )
            }
            Text(
                text = grandPrixName,
                modifier = Modifier.padding(top = 2.dp),
                color = colors.onSurface,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 38.sp,
                letterSpacing = (-0.4).sp
            )
            Text(
                text = circuitName,
                color = colors.onSurfaceVariant,
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                lineHeight = 20.sp,
                letterSpacing = 0.sp
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 156)
@Composable
private fun SessionTopBarPreview() {
    SimpleF1Theme {
        SessionTopBar()
    }
}
