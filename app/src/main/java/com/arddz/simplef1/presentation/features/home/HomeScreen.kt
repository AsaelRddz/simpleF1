package com.arddz.simplef1.presentation.features.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.arddz.simplef1.presentation.features.home.components.ClassificationItem
import com.arddz.simplef1.presentation.features.home.components.PodiumItem
import com.arddz.simplef1.presentation.features.home.components.SessionTopBar
import com.arddz.simplef1.presentation.theme.SimpleF1Theme
import com.arddz.simplef1.presentation.theme.TeamFerrari
import com.arddz.simplef1.presentation.theme.TeamMclaren
import com.arddz.simplef1.presentation.theme.TeamRedbull

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            SessionTopBar(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp)
                    .padding(top = 12.dp),
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(top = 20.dp, bottom = 40.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            SessionPodium()

            SessionClassification()
        }
    }
}

@Composable
fun SessionPodium(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme

    SectionCard(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "PODIUM",
                color = colors.onSurfaceVariant,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 16.sp,
                letterSpacing = 0.65.sp
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "Official Classification",
                color = colors.onSurfaceVariant,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 16.sp,
                letterSpacing = 0.sp
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            PodiumItem(
                position = 2,
                driverName = "Norris",
                teamName = "McLaren",
                timeOrGap = "+3.412s",
                teamColor = TeamMclaren,
                modifier = Modifier.weight(1f)
            )
            PodiumItem(
                position = 1,
                driverName = "Leclerc",
                teamName = "Ferrari",
                timeOrGap = "1:40:33.8",
                teamColor = TeamFerrari,
                modifier = Modifier.weight(1f)
            )
            PodiumItem(
                position = 3,
                driverName = "Verstappen",
                teamName = "Red Bull",
                timeOrGap = "+7.158s",
                teamColor = TeamRedbull,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun SessionClassification(modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme

    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "CLASSIFICATION",
                color = colors.onSurfaceVariant,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 16.sp,
                letterSpacing = 0.3.sp
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = "Gap to Leader",
                color = colors.onSurfaceVariant,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 16.sp,
                letterSpacing = 0.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        SectionCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            ClassificationItem(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
        }
    }
}

@Composable
private fun SectionCard(
    shape: Shape,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 2.dp,
                shape = shape,
                clip = false,
                ambientColor = Color.Black.copy(alpha = 0.04f),
                spotColor = Color.Black.copy(alpha = 0.04f)
            )
            .border(
                width = 1.dp,
                color = Color.Black.copy(alpha = 0.05f),
                shape = shape
            )
            .clip(shape)
            .background(color = colors.surfaceContainer, shape = shape)
            .padding(contentPadding),
        content = content
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    SimpleF1Theme {
        HomeScreen()
    }
}