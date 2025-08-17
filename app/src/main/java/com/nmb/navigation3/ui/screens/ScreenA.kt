package com.nmb.navigation3.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ScreenA(
    onNextButtonClicked : () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Yellow),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier.padding(12.dp),
            text = "Screen A",
            fontSize = 25.sp
        )

        Button(
            modifier = Modifier.wrapContentSize(),
            onClick = {
                onNextButtonClicked.invoke()
            }
        ) {
            Text(
                modifier = Modifier.padding(4.dp),
                text = "Go to Screen B",
            )
        }
    }
}

@Preview
@Composable
fun ScreenAPreview() {
    ScreenA({})
}