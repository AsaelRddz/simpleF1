package com.arddz.simplef1.presentation.features.home.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arddz.simplef1.R
import com.arddz.simplef1.presentation.theme.SimpleF1Theme

@Composable
fun PodiumItem(
    modifier: Modifier = Modifier,
    position: Int = 2,
    driverName: String = "Norris",
    teamName: String = "McLaren",
    timeOrGap: String = "+3.412s",
    teamColor: Color = Color(0xFFFF8000),
    @DrawableRes driverImageRes: Int = R.drawable.ic_launcher_background
) {
    val isWinner = position == 1
    val colors = MaterialTheme.colorScheme

    val avatarSize = if (isWinner) 68.dp else 56.dp
    val ringPadding = if (isWinner) 2.5.dp else 2.dp
    val badgeLabel = if (isWinner) "1ST" else position.toString()
    val badgeOffsetY = if (isWinner) 6.dp else 4.dp
    val avatarBottomSpacing = if (isWinner) 10.dp else 8.dp

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(contentAlignment = Alignment.BottomCenter) {
            Box(
                modifier = Modifier
                    .size(avatarSize)
                    .shadow(
                        elevation = if (isWinner) 4.dp else 1.dp,
                        shape = CircleShape,
                        clip = false
                    )
                    .background(color = teamColor, shape = CircleShape)
                    .padding(ringPadding)
            ) {
                Image(
                    painter = painterResource(driverImageRes),
                    contentDescription = driverName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(colors.surfaceContainerLow)
                )
            }

            Box(
                modifier = Modifier
                    .offset(y = badgeOffsetY)
                    .shadow(elevation = 1.dp, shape = CircleShape, clip = false)
                    .then(
                        if (isWinner) {
                            Modifier.background(color = teamColor, shape = CircleShape)
                        } else {
                            Modifier
                                .border(
                                    width = 1.dp,
                                    color = Color.Black.copy(alpha = 0.08f),
                                    shape = CircleShape
                                )
                                .background(color = colors.surfaceContainer, shape = CircleShape)
                        }
                    )
                    .padding(
                        horizontal = if (isWinner) 10.dp else 8.dp,
                        vertical = 2.dp
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = badgeLabel,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 12.sp,
                    color = if (isWinner) Color.White else colors.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(avatarBottomSpacing + badgeOffsetY))

        DetailPodium(
            position = position,
            driverName = driverName,
            teamName = teamName,
            timeOrGap = timeOrGap,
            teamColor = teamColor,
            isWinner = isWinner,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun DetailPodium(
    position: Int = 2,
    driverName: String = "Norris",
    teamName: String = "McLaren",
    timeOrGap: String = "+3.412s",
    teamColor: Color = Color(0xFFFF8000),
    isWinner: Boolean = position == 1,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val cardShape = RoundedCornerShape(16.dp)
    val cardBackground = if (isWinner) {
        teamColor.copy(alpha = 0.07f)
    } else {
        colors.surfaceContainerLow
    }
    val cardBorderColor = if (isWinner) {
        teamColor.copy(alpha = 0.2f)
    } else {
        Color.Black.copy(alpha = 0.04f)
    }
    val horizontalPadding = when (position) {
        1 -> 12.dp
        2 -> 10.dp
        else -> 6.dp
    }
    val topPadding = if (isWinner) 14.dp else 10.dp
    val bottomPadding = if (isWinner) 12.dp else 10.dp
    val nameFontSize = when (position) {
        1 -> 15.sp
        2 -> 14.sp
        else -> 13.sp
    }

    Column(
        modifier = modifier
            .border(width = 1.dp, color = cardBorderColor, shape = cardShape)
            .background(color = cardBackground, shape = cardShape)
            .padding(
                start = horizontalPadding,
                end = horizontalPadding,
                top = topPadding,
                bottom = bottomPadding
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = driverName,
            fontSize = nameFontSize,
            fontWeight = if (isWinner) FontWeight.Bold else FontWeight.SemiBold,
            lineHeight = if (isWinner) 18.sp else 16.sp,
            color = colors.onSurface,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = teamName,
            fontSize = 11.sp,
            fontWeight = if (isWinner) FontWeight.SemiBold else FontWeight.Medium,
            lineHeight = 14.sp,
            color = if (isWinner) teamColor else colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = timeOrGap,
            fontSize = if (isWinner) 12.sp else 11.sp,
            fontWeight = if (isWinner) FontWeight.SemiBold else FontWeight.Medium,
            fontFamily = FontFamily.Monospace,
            color = if (isWinner) colors.onSurface else colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 1,
            style = MaterialTheme.typography.bodySmall.copy(fontFeatureSettings = "tnum"),
            modifier = Modifier.padding(top = if (isWinner) 6.dp else 4.dp)
        )
    }
}

@Preview(widthDp = 360, heightDp = 200, showBackground = true)
@Composable
fun PodiumItemPreview() {
    SimpleF1Theme {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            PodiumItem(
                position = 2,
                driverName = "Norris",
                teamName = "McLaren",
                timeOrGap = "+3.412s",
                teamColor = Color(0xFFFF8000),
                modifier = Modifier.weight(1f)
            )
            PodiumItem(
                position = 1,
                driverName = "Leclerc",
                teamName = "Ferrari",
                timeOrGap = "1:40:33.8",
                teamColor = Color(0xFFD70022),
                modifier = Modifier.weight(1f)
            )
            PodiumItem(
                position = 3,
                driverName = "Verstappen",
                teamName = "Red Bull",
                timeOrGap = "+7.158s",
                teamColor = Color(0xFF1E40AF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}