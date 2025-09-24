package com.example.practica_1_bandera.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica_1_bandera.R

@Composable
fun InicioScreens(modifier: Modifier){
    Column(modifier = modifier.background(Color.White)) {

        Box(modifier= Modifier.fillMaxWidth().weight(1f))
        {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f).background(Color.Red).fillMaxHeight())
                Spacer(modifier = modifier.width(100.dp))
                Box(modifier = Modifier.weight(3f).background(Color.Red).fillMaxHeight())
            }
        }
        Spacer(modifier = modifier.height(40.dp))
        Box(modifier= Modifier.fillMaxWidth().weight(1f))
        {
            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f).background(Color.Red).fillMaxHeight())
                Spacer(modifier = modifier.width(100.dp))
                Box(modifier = Modifier.weight(3f).background(Color.Red).fillMaxHeight())
            }
        }
    }

}


@Preview(showBackground = true, showSystemUi = false)
@Composable
fun InicioScreensPreview() {
    InicioScreens(modifier = Modifier
        .fillMaxSize())
}