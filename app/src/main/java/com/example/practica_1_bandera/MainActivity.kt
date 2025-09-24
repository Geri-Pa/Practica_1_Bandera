package com.example.practica_1_bandera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica_1_bandera.screens.Box1
import com.example.practica_1_bandera.screens.Box2
import com.example.practica_1_bandera.screens.BoxconImagen

import com.example.practica_1_bandera.ui.theme.Practica_1_BanderaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica_1_BanderaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column( modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                        Box1(modifier = Modifier.fillMaxWidth().padding(8.dp))
                        BoxconImagen(modifier = Modifier.fillMaxWidth().padding(8.dp))
                        Box2(modifier = Modifier.fillMaxWidth().padding(8.dp))
                    }
  //                  Greeting(
  //                      name = "Android",
  //                      modifier = Modifier.padding(innerPadding)
  //                  )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practica_1_BanderaTheme {
        Greeting("Android")
    }
}