package com.example.airthmix

import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.airthmix.ui.theme.AirthmixTheme
import com.example.airthmix.ui.theme.Purple40
import com.example.airthmix.ui.theme.Purple80

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {

}
@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun MyTopAppBar(){

    TopAppBar(
        modifier = Modifier.height(50.dp ),
        title = {
            Text(text = stringResource(id = R.string.app_name))
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Purple40,
            titleContentColor = Purple80,

        ),
        actions = {

        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AirthmixTheme {
        MyTopAppBar()
    }
}