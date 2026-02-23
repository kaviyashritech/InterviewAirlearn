package com.example.interviewairlearn.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun Home (){
    Box(modifier = Modifier.fillMaxSize().background(Color.Blue)){
        Column(modifier = Modifier.fillMaxWidth().align (Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {

            Text(text = "Home")


        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InterviewAirlearnTheme {
        Home()
    }
}