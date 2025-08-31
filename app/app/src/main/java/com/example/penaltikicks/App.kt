package com.example.penaltikicks

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.penaltikicks.ui.theme.PenaltiKicksTheme

@Composable
fun App() {
    GameScreen()
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    PenaltiKicksTheme {
        App()
    }
}