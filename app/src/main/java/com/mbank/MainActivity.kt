package com.mbank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.mbank.ui.theme.MBankTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MBankTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android lover",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val count1 = remember { mutableIntStateOf(0) }
    val count2 = remember { mutableIntStateOf(0) }
    val count3 = remember { mutableIntStateOf(0) }
    val lastClicked = remember { mutableStateOf("") }
    
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Hello $name!",
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        Row(modifier = Modifier.padding(bottom = 16.dp)) {
            Button(onClick = { 
                count1.value++
                lastClicked.value = "Button 1"
            }) {
                Text("Button 1")
            }
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Button(onClick = { 
                count2.value++
                lastClicked.value = "Button 2"
            }) {
                Text("Button 2")
            }
            
            Spacer(modifier = Modifier.width(8.dp))
            
            Button(onClick = { 
                count3.value++
                lastClicked.value = "Button 3"
            }) {
                Text("Button 3")
            }
        }
        
        Text(
            text = "Count  button 1: ${count1.value}",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Count button 2: ${count2.value}",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Count button 3: ${count3.value}",
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Text(
            text = "Last clicked: ${lastClicked.value}",
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MBankTheme {
        Greeting("Android")
    }
}