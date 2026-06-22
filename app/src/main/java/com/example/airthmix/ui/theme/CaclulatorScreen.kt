package com.example.airthmix.ui.theme

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Cyan
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalculatorScreen(modifier: Modifier) {
    var inputState by remember { mutableStateOf("") }
        Column(modifier = modifier.background(Color(0xFFB2DFDB))) {
            Answer( value = inputState)
            Row(modifier = Modifier.fillMaxWidth()) {

                NumButtons(onNumberClick = { digit->
                    inputState += digit
                })
                Airthbtn()

            }
            Row(modifier = Modifier.fillMaxHeight()){
                GetAnswer(Modifier.fillMaxHeight())
                Zerobtn(Modifier.fillMaxHeight(),onNumberClick = { digit ->
                    inputState += digit
                })

            }


    }

}
@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun PreviewCalculatorScreen(){
CalculatorScreen(Modifier)
}