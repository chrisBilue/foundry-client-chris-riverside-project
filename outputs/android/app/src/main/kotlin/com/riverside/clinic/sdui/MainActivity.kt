package com.riverside.clinic.sdui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.riverside.clinic.sdui.designsystem.RiversideTheme
import com.riverside.clinic.sdui.nav.RiversideApp
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RiversideTheme {
                RiversideApp()
            }
        }
    }
}
