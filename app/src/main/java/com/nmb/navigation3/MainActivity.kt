package com.nmb.navigation3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.nmb.navigation3.ui.screens.ScreenA
import com.nmb.navigation3.ui.screens.ScreenB
import com.nmb.navigation3.ui.screens.ScreenC
import com.nmb.navigation3.ui.theme.Navigation3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Navigation3Theme {
                Navigation3Setup()
            }
        }
    }
}


@Composable
fun Navigation3Setup() {
    val backStack = remember { mutableStateListOf<Any>(ScreenAKey) }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when(key){
                is ScreenAKey -> NavEntry(key){
                    ScreenA(
                        onNextButtonClicked = {
                            backStack.add(ScreenBKey)
                        }
                    )
                }

                is ScreenBKey -> NavEntry(key) {
                    ScreenB(
                        onNextButtonClicked = {
                            backStack.add(ScreenCKey)
                        }
                    )
                }

                is ScreenCKey -> NavEntry(key) {
                    ScreenC()
                }


                else -> {
                    error("unknown route: $key")
                }

            }
        }
    )
}



data object ScreenAKey
data object ScreenBKey
data object ScreenCKey











