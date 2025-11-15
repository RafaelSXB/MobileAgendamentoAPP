package com.fabiana.naildesigner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.fabiana.naildesigner.ui.AppNavHost
import com.fabiana.naildesigner.ui.theme.FabianaNailDesignerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FabianaNailDesignerTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val vm: AppointmentViewModel = viewModel()
                    AppNavHost(vm)
                }
            }
        }
    }
}
