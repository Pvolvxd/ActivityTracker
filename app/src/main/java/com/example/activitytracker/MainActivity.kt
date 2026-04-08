package com.example.activitytracker 

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.activitytracker.ui.theme.ActivityTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActivityTrackerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ActivityTracker(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ActivityTracker(modifier: Modifier = Modifier) {
    var activityName by rememberSaveable { mutableStateOf("") }
    var activityCount by rememberSaveable { mutableStateOf(0) }
    var activities by rememberSaveable { mutableStateOf(listOf<String>()) }

    Column(
        modifier = modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Actividades completadas: $activityCount",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = activityName,
            onValueChange = { activityName = it },
            label = { Text("Nombre de actividad") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (activityName.isNotBlank()) {
                activities = activities + activityName
                activityCount++
                activityName = ""
            }
        }) {
            Text("Agregar Actividad")
        }

        Spacer(modifier = Modifier.height(16.dp))

        activities.forEach { activity ->
            Text(
                text = "• $activity",
                modifier = Modifier.padding(4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (activities.isNotEmpty()) {
            Button(
                onClick = {
                    activities = listOf()
                    activityCount = 0
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Limpiar Lista")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewActivityTracker() {
    ActivityTracker()
}