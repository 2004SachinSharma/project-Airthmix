package com.example.airthmix.ui.theme

import android.R.attr.background
import android.R.attr.shape
import android.R.id.background
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Airthbtn() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        val paintBtn = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFB2DFDB),
            contentColor = Purple40,
        )
        val fntSize = 35.sp
        val operators = listOf("+", "-", "x", "/")

        for (i in 0..3) {
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .fillMaxWidth()
                    .size(75.dp)
                    .padding(vertical = 2.dp, horizontal = 6.dp),
                shape = RoundedCornerShape(0.dp, 20.dp, 20.dp, 20.dp),
                colors = paintBtn
            ) {
                Text(
                    text = operators[i],
                    modifier = Modifier
                        .width(50.dp)
                        .height(50.dp)
                        .background(
                            color = Purple80,
                            shape = RoundedCornerShape(
                                topStart = 20.dp,
                                topEnd = 2.dp,
                                bottomStart = 2.dp,
                                bottomEnd = 20.dp
                            )
                        )
                        .wrapContentSize(Alignment.Center)
                        ,

                    fontSize = fntSize,
                    fontWeight = FontWeight.Bold,
                    )
            }
        }


    }
}