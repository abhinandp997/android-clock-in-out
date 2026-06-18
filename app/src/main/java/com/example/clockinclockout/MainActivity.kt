package com.example.clockinclockout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.clockinclockout.ui.theme.ClockInClockOutTheme
import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClockInClockOutTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    @Composable
    fun ClockInOutScreenWithPersistence() {
        val context = LocalContext.current
        val sharedPreferences = remember {
            context.getSharedPreferences("clock_data", Context.MODE_PRIVATE)
        }

        var clockInTime by remember {
            mutableStateOf<Long?>(sharedPreferences.getLong("clock_in_time", -1).takeIf { it != -1L })
        }
        var clockOutTime by remember {
            mutableStateOf<Long?>(sharedPreferences.getLong("clock_out_time", -1).takeIf { it != -1L })
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = {
                clockInTime = System.currentTimeMillis()
                sharedPreferences.edit().putLong("clock_in_time", clockInTime!!).apply()
            }) {
                Text("Clock In")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                clockOutTime = System.currentTimeMillis()
                sharedPreferences.edit().putLong("clock_out_time", clockOutTime!!).apply()
            }) {
                Text("Clock Out")
            }
            Spacer(modifier = Modifier.height(16.dp))

            clockInTime?.let {
                Text("Clock In: ${(it)}")
            }
            clockOutTime?.let {
                Text("Clock Out: ${(it)}")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ClockInClockOutTheme {
        Greeting("Android")
    }
}