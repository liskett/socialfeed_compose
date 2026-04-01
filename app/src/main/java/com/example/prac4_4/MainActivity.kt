package com.example.prac4_4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prac4_4.ui.theme.Prac4_4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Prac4_4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    val viewModel: SocialFeedViewModel = viewModel()
                    viewModel.init(this)
                    SocialFeedScreen(viewModel = viewModel)
                }
            }
        }
    }
}