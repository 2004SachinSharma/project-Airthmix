package com.example.airthmix.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GetAnswer(modifier: Modifier) {
    val paintBtn =
        ButtonDefaults.buttonColors(containerColor = Purple40, contentColor = Color(0xFFB2DFDB))
    val fntSize = 15.sp
    val txtColor = Purple80

    Button(
        onClick = { /*TODO*/ },
        modifier = modifier
            .width(300.dp)
            .padding(3.dp), shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 0.dp),
        colors = paintBtn
    ) {
        Text(
            text = "=",
            color = txtColor,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

    }
}