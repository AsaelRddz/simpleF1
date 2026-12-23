package com.arddz.simplef1.presentation.features.home

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.arddz.simplef1.presentation.theme.SimpleF1Theme

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Hello Android!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    SimpleF1Theme {
        HomeScreen()
    }
}
