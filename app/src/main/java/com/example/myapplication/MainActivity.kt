package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Box (
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting() {
    var counter1 by remember { mutableStateOf(0) }
    var counter2 by remember { mutableStateOf(0) }
    var counter3 by remember { mutableStateOf(0) }
    var lastClickedButton by remember { mutableStateOf("") }

    Column (horizontalAlignment = Alignment.CenterHorizontally){
        Row {
            Text("Counter 1: $counter1 | ")
            Text("Counter 2: $counter2 | ")
            Text("Counter 3: $counter3 | ")

        }
        Row {
            Button(onClick = {
                counter1++
                lastClickedButton = "Button 1"
            }) {
                Text("Button 1")
            }
            Button(onClick = {
                counter2++
                lastClickedButton = "Button 2"
            }) {
                Text("Button 2")
            }
            Button(onClick = {
                counter3++
                lastClickedButton = "Button 3"
            }) {
                Text("Button 3")
            }

        }
        Text("Last clicked button: $lastClickedButton", modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp))
    }


}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

    Greeting()

}