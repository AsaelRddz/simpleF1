package com.arddz.simplef1.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arddz.simplef1.presentation.theme.SimpleF1Theme


/** Displays custom Compose content using the badge's default colors and text style. */
@Composable
fun InfoBadge(
    modifier: Modifier = Modifier,
    shape: Shape = CircleShape,
    contentPadding: PaddingValues = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
    content: @Composable () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .shadow(
                elevation = 1.dp,
                shape = shape,
                clip = false,
                ambientColor = Color.Black.copy(alpha = 0.04f),
                spotColor = Color.Black.copy(alpha = 0.04f)
            )
            .border(
                width = 1.dp,
                color = Color.Black.copy(alpha = 0.04f),
                shape = shape
            )
            .background(
                color = colors.surfaceContainer,
                shape = shape
            )
            .padding(contentPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Default color for the badge content.
        CompositionLocalProvider(LocalContentColor provides colors.onSurfaceVariant) {
            // Default text style unless the content overrides it.
            ProvideTextStyle(
                value = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 16.sp,
                    letterSpacing = 0.sp
                ),
                content = content
            )
        }
    }
}

@Preview(widthDp = 360, heightDp = 64, showBackground = true)
@Composable
private fun InfoBadgePreview() {
    SimpleF1Theme {
        InfoBadge(modifier = Modifier) {
            Text("24 May 2026")
        }
    }
}
