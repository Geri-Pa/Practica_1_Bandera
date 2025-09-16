package com.example.practica_1_bandera.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.practica_1_bandera.R


@Composable
fun Box1(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .width(450.dp)
            .size(275.dp)
            .background(Color(0xFF006847) )
    ) {
    }
}

@Composable
fun BoxconImagen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .width(450.dp)
            .size(275.dp)
            .background(Color.White)
    ) {
        Image(
            painter = painterResource(id = R.drawable.mexico),
            contentDescription = null,
            modifier = Modifier.align(Alignment.Center)
                .size(200.dp)
                .rotate(90f)
        )
    }
}
@Composable
fun Box2(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxWidth()
            .width(450.dp)
            .size(275.dp)
            .background(Color(0xFFCE1126))
    ) {
    }
}