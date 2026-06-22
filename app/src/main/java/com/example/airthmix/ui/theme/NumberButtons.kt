package com.example.airthmix.ui.theme

import android.R.attr.textStyle
import androidx.compose.animation.expandHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Cyan
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.Yellow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.format.TextStyle

@Composable
fun NumButtons(onNumberClick: (String) -> Unit) {
    val paintBtn =
        ButtonDefaults.buttonColors(containerColor = Purple40, contentColor = Color(0xFFB2DFDB))
    val fntSize = 15.sp
    val txtColor = Purple80

    Column(modifier = Modifier.padding(2.dp)) {
        Row {
            for (n in 1..3) {
                Button(
                    onClick = { onNumberClick(n.toString())  },
                    modifier = Modifier
                        .size(100.dp)
                        .padding(3.dp),
                    shape = RoundedCornerShape(30.dp, 4.dp, 30.dp, 4.dp),
                    colors = paintBtn
                ) {
                    Text(
                        text = n.toString(),
                        fontSize = fntSize,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Row{
            for (n in 4..6) {
                Button(
                    onClick = { onNumberClick(n.toString())  },
                    modifier = Modifier
                        .size(100.dp)
                        .padding(3.dp),
                    shape = RoundedCornerShape(30.dp, 4.dp, 30.dp, 4.dp),
                    colors = paintBtn
                ) {
                    Text(
                        text = n.toString(),
                        fontSize = fntSize,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Row{
             var value : Int
            for (n in 7..9) {
                Button(
                    onClick = { onNumberClick(n.toString()) },
                    modifier = Modifier
                        .size(100.dp)
                        .padding(3.dp),
                    shape = RoundedCornerShape(30.dp, 4.dp, 30.dp, 4.dp),
                    colors = paintBtn,

                ) {

                    Text(
                        text = n.toString(),
                        fontSize = fntSize,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun Zerobtn(modifier: Modifier = Modifier, onNumberClick: (String) -> Unit) { // this zero button will be used in NumberButtons.kt , for managing it into the same column layout as other operator buttons
    Button(
        onClick = { onNumberClick("0")},
        modifier = modifier
            .fillMaxWidth()
            .padding(3.dp),
        shape = RoundedCornerShape(5.dp, 20.dp, 0.dp, 20.dp),
        colors = ButtonDefaults.buttonColors(Purple40, contentColor = Color(0xFFB2DFDB))
    ) {
        Text(text = "0")
    }
}
