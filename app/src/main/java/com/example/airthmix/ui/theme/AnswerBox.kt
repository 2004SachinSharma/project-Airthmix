package com.example.airthmix.ui.theme

import android.graphics.Color.red
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.graphics.Color.Companion.Yellow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.format.TextStyle

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Answer(value: String = "") {
    Box(
        modifier = Modifier
            .background(
                color = Black, shape = RoundedCornerShape(
                    bottomStart = 800.dp,
                    bottomEnd = 800.dp,
                    topStart = 880.dp,
                    topEnd = 800.dp

                )
            )
            .height(400.dp)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            lineHeight = 70.sp,
            text = value ,
            modifier = Modifier.align(Alignment.BottomEnd)
                .horizontalScroll(rememberScrollState()),
            color = Yellow,
            fontSize = 80.sp,
            maxLines = 2 // Todays work ends here , what I done today (done UI work almost completely)
         //TODO: make a reset button to 0 and delete button too!!
        )
    }
}